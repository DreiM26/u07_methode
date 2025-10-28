// u07_methode
// auf7.1

	public class Rechner
	{
		public int potenziere (int basis, int exponent)
		{
			if (exponent < 0) 
			{
            return 0;
        	}
         if (exponent == 0)
			{
            return 1;
 	      }

         int ergebnis = 1;

         for (int i = 0; i < exponent; i++)
			{
            ergebnis = ergebnis * basis;
         }
					// Wenn basis = 3 und exponent = 4 ist:
					//
    				// Initialisierung: ergebnis = 1
               //
    				// 1. Durchlauf (i=0): ergebnis = 1×3=3
					//
    				// 2. Durchlauf (i=1): ergebnis = 3×3=9
					//
					// 3. Durchlauf (i=2): ergebnis = 9×3=27
					//
					// 4. Durchlauf (i=3): ergebnis = 27×3=81
					//
					// Schleifenende: Die Schleife stoppt, und ergebnis ist 81 (34).

         return ergebnis;
		}
	}
