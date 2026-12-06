package defpackage;

import java.util.logging.Logger;
public abstract class yi6 {
    public static yi6 a(Class cls) {
        if (System.getProperty("java.vm.name").equalsIgnoreCase("Dalvik")) {
            String simpleName = cls.getSimpleName();
            tk tkVar = new tk((byte) 0);
            tkVar.b = simpleName;
            return tkVar;
        }
        String simpleName2 = cls.getSimpleName();
        tk tkVar2 = new tk((byte) 1);
        tkVar2.b = Logger.getLogger(simpleName2);
        return tkVar2;
    }

    public abstract void b(String str);
}
