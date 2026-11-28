import java.util.Arrays;
import java.util.Random;

class OrdenamientoExterno {
	static int movimientos=0, movimientos2=0;
	static int comparaciones2=0;
	static int comparaciones3=0;
	public static int[] intercalar(int[]lista_a, int[]lista_b) {
		int[]resultado=new int[lista_a.length+lista_b.length];
		
		int i=0, j=0, k=0;
		
		while(i<lista_a.length && j<lista_b.length) {
			
			comparaciones2++;
			
			if(lista_a[i]<=lista_b[j]) {
				
				resultado[k++]=lista_a[i++];
			}else {
				resultado[k++]=lista_b[j++];
			}
			movimientos++;
		}
		while(i<lista_a.length) {
			resultado[k++]=lista_a[i++];
			movimientos++;
		}
		while(j<lista_b.length) {
			resultado[k++]=lista_b[j++];
			movimientos++;
		}
		
		
		return resultado;
	}
	
	public static int[] ordenamietoMezclaDirecta(int[]numeros) {
		
		//caso base
		
		if(numeros.length<=1) {
			return numeros;
		}
		
		//Dividimos nuetro vector en dos
		
		int mitad=numeros.length/2;
		int[]izquierda=Arrays.copyOfRange(numeros, 0, mitad);
		int[]derecha=Arrays.copyOfRange(numeros, mitad, numeros.length);
		
		// Ordenar vectores auxiliares
		
		int []izqOrdenado=ordenamietoMezclaDirecta(izquierda);
		int []derOrdenado=ordenamietoMezclaDirecta(derecha);
		
		return mezclaDirecta(izqOrdenado, derOrdenado);
	}
	
	private static int[] mezclaDirecta(int[]izquierda, int[]derecha) {
		
		int[]resultado=new int [izquierda.length+derecha.length];
		
		//Variables auxiliares
		
		int izq=0, der=0, result=0;
		
		while(izq<izquierda.length && der<derecha.length) {
			if(izquierda[izq]<derecha[der]) {
				resultado[result++]=izquierda[izq++];
				comparaciones3++;
			}else {
				resultado[result++]=derecha[der++];
			}
			movimientos2++;
		}
		
		while(izq<izquierda.length) {
			resultado[result++]=izquierda[izq++];
			movimientos2++;
		}
		while(der<derecha.length) {
			resultado[result++]=derecha[der++];
			movimientos2++;
		}
		
		//retornar el vector ordenado
		return resultado;
	}
	
	public int[] crearArregloOriginal(int tamano){
		Random r=new Random();
		
		int[]numeros=new int[tamano];
		
		for(int i=0; i<numeros.length; i++) {
			numeros[i]=r.nextInt(tamano);
		}
		
		return numeros;
	}
	
	//Mezcla Natural

	    private long recorridos = 0;
	    private long comparaciones = 0;
	    private long intercambios = 0;

	    public void ordenarMezclaNatural(int[] datos) {

	        while (!estaOrdenado(datos)) {

	            recorridos++;

	            int inicio1 = 0;

	            while (inicio1 < datos.length - 1) {

	                int fin1 = encontrarFinSecuencia(datos, inicio1);

	                if (fin1 == datos.length - 1) {
	                    break;
	                }

	                int inicio2 = fin1 + 1;
	                int fin2 = encontrarFinSecuencia(datos, inicio2);

	                mezclar(datos, inicio1, fin1, inicio2, fin2);

	                inicio1 = fin2 + 1;
	            }
	        }
	    }
	    
	    private int encontrarFinSecuencia(int[] datos, int inicio) {

	        while (inicio < datos.length - 1) {

	            comparaciones++;

	            if (datos[inicio] <= datos[inicio + 1]) {
	                inicio++;
	            } else {
	                break;
	            }
	        }

	        return inicio;
	    }
	    
	    private void mezclar(int[] datos, int inicio1, int fin1,
            int inicio2,
            int fin2) {

			int[] aux = new int[fin2 - inicio1 + 1];
			
			int i = inicio1;
			int j = inicio2;
			int k = 0;
			
			while (i <= fin1 && j <= fin2) {
			
			   comparaciones++;
			
			   if (datos[i] <= datos[j]) {
			       aux[k++] = datos[i++];
			   } else {
			       aux[k++] = datos[j++];
			   }
			}
			
			while (i <= fin1) {
			   aux[k++] = datos[i++];
			}
			
			while (j <= fin2) {
			   aux[k++] = datos[j++];
			}
			
			for (int x = 0; x < aux.length; x++) {

		   datos[inicio1 + x] = aux[x];
		
		   intercambios++;
			}
	    }
	    
	    
	    private boolean estaOrdenado(int[] datos) {

	        for (int i = 0; i < datos.length - 1; i++) {

	            comparaciones++;

	            if (datos[i] > datos[i + 1]) {
	                return false;
	            }
	        }

	        return true;
	    }

	    public long getRecorridos() {
	        return recorridos;
	    }

	    public long getComparaciones() {
	        return comparaciones;
	    }

	    public long getIntercambios() {
	        return intercambios;
	    }

		public void setRecorridos(long recorridos) {
			this.recorridos = recorridos;
		}

		public void setComparaciones(long comparaciones) {
			this.comparaciones = comparaciones;
		}

		public void setIntercambios(long intercambios) {
			this.intercambios = intercambios;
		}
	    
	}


public class PruebaAlgoritmosOrdenamiento {

	public static void main(String[] args) {
		Random r=new Random();
		
		OrdenamientoExterno oe=new OrdenamientoExterno();
		
		int tamano=1000;
		int tamanoIn=500;
		
		while(tamano<=1000000) {
			
			System.out.println("\n"+"=========== Algoritmos de ordenamiento externo con  "+tamano+ " ==========="+"\n");
			
			int[]datosOriginal=oe.crearArregloOriginal(tamano);
			
			int[]datos_a=new int [tamanoIn]; 
			for(int i=0; i<datos_a.length; i++) {
				datos_a[i]=r.nextInt();
			}
			Arrays.sort(datos_a);
			
			
			int[]datos_b=new int[tamanoIn];
			for(int j=0; j<datos_b.length; j++) {
				datos_b[j]=r.nextInt();
			}
			Arrays.sort(datos_b);
			
			//------------------- INTERCALAR ------------------------
			
			System.out.println("----- Intercalar -------");
			long tFin, tInicio;
			
			oe.movimientos=0;
			oe.comparaciones2=0;
			
			tInicio=System.nanoTime();
			int[]listaOrdenada=OrdenamientoExterno.intercalar(datos_a, datos_b);
			tFin=System.nanoTime();
			System.out.println("Tiempo de ejecucion: "+(tFin-tInicio)+" Nanosegundos");
			System.out.println("Recorridos: "+oe.movimientos);
			System.out.println("Intercambios: "+0 );
			System.out.println("Comparaciones: "+oe.comparaciones2);
			System.out.println();
			
			tamanoIn*=10;
			
			//-------------------MEZCLA DIRECTA ------------------------
			
			System.out.println("----- Mezcla Directa -------");
			
			int[]datos= datosOriginal.clone();
			long tInicio2, tFin2;
			
			oe.movimientos2=0;
			oe.comparaciones3=0;
			
			tInicio2=System.nanoTime();
			int[]ordenado=OrdenamientoExterno.ordenamietoMezclaDirecta(datos);
			tFin2=System.nanoTime();
			
			System.out.println("Tiempo de ejecucion: "+(tFin2-tInicio2)+" Nanosegundos");
			System.out.println("Recorridos: "+oe.movimientos2);
			System.out.println("Comparaciones: "+oe.comparaciones3);
			System.out.println("Intercambios: "+0);
			System.out.println();
			
			//-------------------MEZCLA NATURAL------------------------
			
			System.out.println("------- Mezcla Natural --------");
			int[]numeros=datosOriginal.clone();
			long tInicio3, tFin3;
		
			oe.setComparaciones(0);
			oe.setIntercambios(0);
			oe.setRecorridos(0);
			
			tInicio3=System.nanoTime();
			oe.ordenarMezclaNatural(numeros);
			tFin3=System.nanoTime();
			
			System.out.println("Tiempo de ejecucion: "+(tFin3-tInicio3));
			System.out.println("Intercambios: "+oe.getIntercambios());
			System.out.println("Comparaciones: "+oe.getComparaciones());
			System.out.println("Recorridos: "+oe.getRecorridos());
			tamano*=10;
		}
	}

}
