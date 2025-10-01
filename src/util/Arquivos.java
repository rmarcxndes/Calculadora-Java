package util;
import modelo.*;
import java.io.*;
import java.sql.SQLOutput;
import java.util.List;

public class Arquivos {
    public static void SalvarDados(List<Financiamento> lista) {
        try (FileWriter writer = new FileWriter("financiamentos.txt")) {
            for (Financiamento f : lista) {
                writer.write(f.toString());
                writer.write("\n");
            }
            System.out.println("Os finaciamentos estão salvos no arquivo 'financiamentos.txt'");
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public static void LerDados() {
        try (BufferedReader reader = new BufferedReader(new FileReader("financiamentos.txt"))) {
            String linha;
            while ((linha = reader.readLine()) != null) {
                System.out.println((linha));
            }
        } catch (IOException e) {
            System.out.println("Erro ao ler o arquivo" + e.getMessage());
        }
    }

    public static void SalvarObjeto(List<Financiamento> lista) {
        try (ObjectOutputStream out = new ObjectOutputStream(new FileOutputStream("Financiamentos.test"))) {
            out.writeObject(lista);
            System.out.println("Lista de Financiamentos serializada em 'Financiamentos.test");
        } catch (FileNotFoundException e) {
            e.printStackTrace();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public static List<Financiamento> lerObjeto() {
        try (ObjectInputStream in = new ObjectInputStream(new FileInputStream("Financiamentos.test"))) {
            List<Financiamento> lista = (List<Financiamento>) in.readObject();
            System.out.println("Objetos lidos com sucesso do arquivo 'Financiamentos.test");
            return lista;
        } catch (IOException | ClassNotFoundException e) {
            e.printStackTrace();
            return null;
        }
    }
}
