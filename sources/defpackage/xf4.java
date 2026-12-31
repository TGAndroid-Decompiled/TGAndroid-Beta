package defpackage;

import android.util.Log;
import j$.util.DesugarCollections;
import java.io.File;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.atomic.AtomicMarkableReference;
public final class xf4 implements v19 {
    public Object a;
    public Object b;
    public Object c;
    public Object d;
    public Object e;
    public Object f;
    public Object h;

    public xf4(Set set, cu cuVar, String str, String str2, rna rnaVar) {
        Set unmodifiableSet;
        if (set == null) {
            unmodifiableSet = Collections.EMPTY_SET;
        } else {
            unmodifiableSet = DesugarCollections.unmodifiableSet(set);
        }
        this.b = unmodifiableSet;
        cu cuVar2 = cuVar == null ? Collections.EMPTY_MAP : cuVar;
        this.d = cuVar2;
        this.a = str;
        this.e = str2;
        this.f = rnaVar == null ? rna.a : rnaVar;
        HashSet hashSet = new HashSet(unmodifiableSet);
        Iterator it = cuVar2.values().iterator();
        if (!it.hasNext()) {
            this.c = DesugarCollections.unmodifiableSet(hashSet);
            return;
        }
        throw zo6.l(it);
    }

    public static synchronized void c(File file) {
        synchronized (xf4.class) {
            if (file.exists()) {
                if (file.isDirectory()) {
                    return;
                }
                String str = "Unexpected non-directory file: " + file + "; deleting file and creating new directory.";
                if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                    Log.d("FirebaseCrashlytics", str, null);
                }
                file.delete();
            }
            if (!file.mkdirs()) {
                Log.e("FirebaseCrashlytics", "Could not create Crashlytics-specific directory: " + file, null);
            }
        }
    }

    public static boolean d(File file) {
        File[] listFiles = file.listFiles();
        if (listFiles != null) {
            for (File file2 : listFiles) {
                d(file2);
            }
        }
        return file.delete();
    }

    public static List e(Object[] objArr) {
        if (objArr == null) {
            return Collections.EMPTY_LIST;
        }
        return Arrays.asList(objArr);
    }

    public final void a(String str) {
        File file = new File((File) this.b, str);
        if (file.exists() && d(file)) {
            String str2 = "Deleted previous Crashlytics file system: " + file.getPath();
            if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                Log.d("FirebaseCrashlytics", str2, null);
            }
        }
    }

    public final File b(String str, String str2) {
        File file = new File((File) this.d, str);
        file.mkdirs();
        return new File(file, str2);
    }

    @Override
    public final Object mo4get() {
        return new lma((rea) ((v19) this.a).mo4get(), (rda) ((v19) this.b).mo4get(), (qda) ((v19) this.c).mo4get(), (qye) ((v19) this.d).mo4get(), (a83) ((v19) this.e).mo4get(), (nt8) ((v19) this.f).mo4get(), (ux2) ((v9) this.h).a);
    }

    public xf4(String str, xf4 xf4Var, f17 f17Var) {
        this.d = new gk4(this, false);
        this.e = new gk4(this, true);
        this.f = new zh2();
        this.h = new AtomicMarkableReference(null, false);
        this.a = str;
        this.b = new ej7(xf4Var);
        this.c = f17Var;
    }
}
