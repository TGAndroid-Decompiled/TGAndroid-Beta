package defpackage;

import java.io.File;
public final class vw7 implements j46 {
    public static final nu7 j = new Object();
    public final k23 a;
    public final File b;
    public final ol1 c;
    public final String d;
    public final String e;
    public final String f;
    public final wx7 g;
    public final d1c h;
    public final d1c i;

    public vw7(k23 k23Var, File file) {
        k23Var.getClass();
        this.a = k23Var;
        this.b = file;
        Object obj = yw7.b;
        this.c = new ol1(new fd3(file, null, (byte) 1), v94.a, -2, y31.a, (byte) 0);
        this.d = ".lock";
        this.e = ".version";
        this.f = "fcntl failed: EAGAIN";
        this.g = new wx7();
        this.h = new d1c(new sw7(this, (byte) 1));
        this.i = new d1c(new sw7(this, (byte) 0));
    }

    public static void f(File file) {
        File parentFile = file.getCanonicalFile().getParentFile();
        if (parentFile != null) {
            parentFile.mkdirs();
            if (!parentFile.isDirectory()) {
                a00.b(file, "Unable to create parent directories of ");
                return;
            }
        }
        if (!file.exists()) {
            file.createNewFile();
        }
    }

    @Override
    public final Object a(sd3 sd3Var) {
        if (this.i.b != sye.c) {
            return new Integer(zxa.b.nativeIncrementAndGetCounterValue(((zxa) this.i.getValue()).a));
        }
        return bje.c(this.a, new rw7(this, null, (byte) 1), sd3Var);
    }

    @Override
    public final Object b(x13 x13Var) {
        if (this.i.b != sye.c) {
            return new Integer(zxa.b.nativeGetCounterValue(((zxa) this.i.getValue()).a));
        }
        return bje.c(this.a, new rw7(this, null, (byte) 0), x13Var);
    }

    @Override
    public final java.lang.Object c(defpackage.c15 r9, defpackage.x13 r10) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vw7.c(c15, x13):java.lang.Object");
    }

    @Override
    public final iv4 d() {
        return this.c;
    }

    @Override
    public final java.lang.Object e(defpackage.q15 r18, defpackage.x13 r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vw7.e(q15, x13):java.lang.Object");
    }
}
