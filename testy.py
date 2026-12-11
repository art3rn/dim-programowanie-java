#!/usr/bin/env python3
"""Testy kontraktów wejścia i granic rabatu; wymagają JDK 11+."""
import os
from pathlib import Path
import subprocess
import shutil
import tempfile
import unittest

ROOT = Path(__file__).resolve().parent
JAVA = Path(os.environ['JAVA_HOME']) / 'bin' if 'JAVA_HOME' in os.environ else Path(shutil.which('javac')).parent

class Programy(unittest.TestCase):
    def run_java(self, project, args=(), stdin=''):
        source = ROOT / project / 'src' / 'Main.java'
        self.assertTrue(source.exists(), f'Brak programu {project}')
        with tempfile.TemporaryDirectory() as out:
            subprocess.run([str(JAVA/'javac'), '--release', '11', '-encoding', 'UTF-8', '-d', out, str(source)], check=True)
            return subprocess.run([str(JAVA/'java'), '-cp', out, 'Main', *args], input=stdin, text=True, capture_output=True, check=True).stdout

    def test_warunki_rozrozniaja_wlasciciela_goscia_i_brak_danych(self):
        self.assertIn('Tu siedzi właściciel', self.run_java('Warunki', ['Jan','Kowalski']))
        self.assertIn('Anna Nowak', self.run_java('Warunki', ['Anna','Nowak']))
        self.assertIn('dokładnie 2', self.run_java('Warunki'))
        self.assertIn('dokładnie 2', self.run_java('Warunki', ['Jan']))

    def test_obie_petle_zachowuja_kolejnosc_i_nie_dopisza_przecinka(self):
        self.assertEqual('2, -3, 10\n2, -3, 10\n', self.run_java('Petle', ['2','-3','10']))
        self.assertEqual('\n\n', self.run_java('Petle'))

    def test_tabliczka_ma_prawidlowy_rozmiar_i_iloczyny(self):
        self.assertIn('1\t2\t3\n2\t4\t6\n', self.run_java('Tabliczka', stdin='2\n3\n'))
        self.assertIn('dodatnie', self.run_java('Tabliczka', stdin='0\n3\n'))
        self.assertIn('całkowite', self.run_java('Tabliczka', stdin='abc\n'))

    def test_srednia_nie_ucina_czesci_ulamkowej(self):
        self.assertEqual(2, self.run_java('Srednia', stdin='2\n3\n').count('Średnia to: 2.5'))
        self.assertEqual(2, self.run_java('Srednia', stdin='-2.5\n1.5\n').count('Średnia to: -0.5'))

    def test_steam_pusta_lista_pierwsza_oferta_i_granice_filtrow(self):
        self.assertTrue((ROOT/'JavaApi/src/Api.java').exists(), 'Brak programu API')
        with tempfile.TemporaryDirectory() as out:
            test = Path(out)/'TestSteam.java'
            test.write_text('''import org.json.*;
public class TestSteam {
 public static void main(String[] args) throws Exception {
  JSONObject dane = Api.pobierz(args[0]);
  Zadanie8.wypisz(dane);
  System.out.println("--50--"); Zadanie9.wypisz(dane,50);
  System.out.println("--75--"); Zadanie9.wypisz(dane,75);
 }
}''')
            cp = str(ROOT/'JavaApi/lib/json-20250517.jar')
            sources = list((ROOT/'JavaApi/src').glob('*.java'))
            subprocess.run([str(JAVA/'javac'), '--release', '11', '-encoding', 'UTF-8', '-cp', cp, '-d', out, *map(str,sources), str(test)], check=True)
            fixture = Path(out)/'oferty.json'
            fixture.write_text('{"specials":{"items":[{"name":"A","discount_percent":49},{"name":"B","discount_percent":50},{"name":"C","discount_percent":74},{"name":"D","discount_percent":75},{"name":"E","discount_percent":76}]}}')
            def execute():
                return subprocess.run([str(JAVA/'java'), '-cp',out+os.pathsep+cp,'TestSteam',fixture.as_uri()],capture_output=True,text=True,check=True).stdout
            self.assertEqual('A, rabat: 49%\n--50--\nB: 50%\nC: 74%\nD: 75%\nE: 76%\n--75--\nD: 75%\nE: 76%\n', execute())
            fixture.write_text('{"specials":{"items":[]}}')
            self.assertEqual('--50--\n--75--\n', execute())

if __name__ == '__main__':
    unittest.main(verbosity=2)
