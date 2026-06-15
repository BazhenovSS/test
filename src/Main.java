//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
void main() {
    //TIP Press <shortcut actionId="ShowIntentionActions"/> with your caret at the highlighted text
    // to see how IntelliJ IDEA suggests fixing it.
    IO.println(String.format("Hello and welcome!"));

    for (int i = 1; i <= 5; i++) {
        //TIP Press <shortcut actionId="Debug"/> to start debugging your code. We have set one <icon src="AllIcons.Debugger.Db_set_breakpoint"/> breakpoint
        // for you, but you can always add more by pressing <shortcut actionId="ToggleLineBreakpoint"/>.
        IO.println("i = " + i);
        int[] dfdf = {,};
    }

    String src = "C:\\Users\\Баженов Сергей\\IdeaProjects\\test\\src\\log.txt";
    String src2 = "C:\\Users\\Баженов Сергей\\IdeaProjects\\test\\src\\log2.txt";
    String copy = "C:\\Users\\Баженов Сергей\\IdeaProjects\\test\\src\\copy.txt";
    String copy2 = "C:\\Users\\Баженов Сергей\\IdeaProjects\\test\\src\\copy2.txt";

    Path file = Paths.get(src);
    System.out.println(file);
    System.out.println(file.getParent());
    System.out.println(file.getFileName());
    System.out.println(file.getRoot());
    System.out.println(file.toAbsolutePath());
    System.out.println(file.normalize());
    System.out.println(file.getNameCount());
    System.out.println(file.getName(0));
    System.out.println(file.getName(1));
    System.out.println(file.getName(2));
    System.out.println(file.getName(3));
    System.out.println(file.getName(4));
    System.out.println(file.getName(5));
    Calendar calendar = new GregorianCalendar(2019, 03, 12);
    System.out.println(calendar.getTime());
    LocalTime now = LocalTime.now();
    System.out.println(now.getHour());
    System.out.println(now.getMinute());
    System.out.println(now.getSecond());
    System.out.println(now.getNano());



/*
    try (FileReader input = new FileReader(src);
         FileReader input1 = new FileReader(copy);
         FileReader input2 = new FileReader(copy2);
         FileWriter output1 = new FileWriter(copy);
         FileWriter output2 = new FileWriter(copy2);
         FileWriter outputF = new FileWriter(src2);
         BufferedReader br = new BufferedReader(input);) {

        int ch = 0;
       // System.out.println(br.readLine());
        // System.out.println(input.available());
        for (int i = 0; input.ready(); i++) {
            int real = br.read();
            //input.skip(1);
            if (i % 2 == 0) {
                output1.write(real);
            } else {
                output2.write(real);
            }
            ch++;
        }

        output1.close();
        output2.close();
        for (int i = 0; 0 < ch--; i++) {
            //input.skip(1);
            if (i % 2 == 0) {
                int real = input1.read();
                System.out.println((char)real);
                outputF.write(real);
            } else {
                int real = input2.read();
                System.out.println((char)real);
                outputF.write(real);
            }
        }
    } catch (FileNotFoundException e) {
        System.out.println("File not found");
    } catch (IOException e) {
        System.out.println("Проблема с чтением или записью данных");
    }*/

    try(FileInputStream input = new FileInputStream(src);
        FileOutputStream output = new FileOutputStream(copy))
    {
        byte[] buffer = new byte[513]; // 64Kb
        while (input.available() > 0)
        {
            int real = input.read(buffer);
            output.write(buffer, 0, real);
        }
    } catch (FileNotFoundException e) {
        throw new RuntimeException(e);
    } catch (IOException e) {
        throw new RuntimeException(e);
    }

    ArrayList<String> list = new ArrayList<String>();
    Collections.addAll(list, "a=2", "b=3", "c=4", "d==3");

    Map<String, String> result = list.stream()
            .map( e -> e.split("=") )
            .filter( e -> e.length == 2 )
            .collect( Collectors.toMap(e -> e[0], e -> e[1]) );
    System.out.println(result);
}

