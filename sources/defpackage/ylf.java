package defpackage;
public abstract class ylf {
    public static x6f a;

    public static synchronized glf a(jkf jkfVar) {
        glf glfVar;
        synchronized (ylf.class) {
            x6f x6fVar = a;
            if (x6fVar == null) {
                x6fVar = new x6f((byte) 3);
                a = x6fVar;
            }
            glfVar = (glf) x6fVar.c(jkfVar);
        }
        return glfVar;
    }
}
