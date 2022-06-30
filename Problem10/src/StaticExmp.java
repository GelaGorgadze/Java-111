 public class StaticExmp {
        static StaticExmp staticExmp=new StaticExmp();
        static int n=4;
        static int i=returnintStatic();

        static int k=3;
        int j=returnInt();

        static {
            System.out.println("statik blok");
        }
        {
            System.out.println("clean");
        }

        public StaticExmp() {
            System.out.println("konstruktor");
        }

        static int returnintStatic() {
            System.out.println(n);
            System.out.println(k);
            System.out.println("return statik int");
            return 1;
        }
        int returnInt() {
            System.out.println("return int");
            return 1;
        }
}
