package defpackage;

import android.os.Environment;
import android.provider.MediaStore;
import java.util.ArrayList;
import org.telegram.messenger.a;
public final class x35 {
    public static volatile x35 n;
    public static final pl2 o = new pl2((byte) 2);
    public final y35 b;
    public t35 d;
    public boolean e;
    public boolean f;
    public boolean i;
    public boolean j;
    public final o11 l;
    public volatile boolean m;
    public final qv3 a = new qv3("galleryStore", 10);
    public final ArrayList c = new ArrayList();
    public int g = -1;
    public final ArrayList h = new ArrayList();
    public final dp4 k = new dp4(this, (byte) 19);

    public x35() {
        String str;
        ?? obj = new Object();
        obj.a = -1L;
        obj.b = -4611686018427387904L;
        this.l = obj;
        try {
            str = Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DCIM).getAbsolutePath() + "/Camera/";
        } catch (Exception e) {
            tk4.g(e, true);
            str = null;
        }
        this.b = new y35(new ud7(a.b), new s35(xo6.M0(2131754252, null), xo6.M0(2131754245, null), xo6.M0(2131754240, null), xo6.M0(2131748827, null), o), str);
    }

    public static x35 a() {
        x35 x35Var;
        x35 x35Var2 = n;
        if (x35Var2 == null) {
            synchronized (x35.class) {
                x35Var = n;
                if (x35Var == null) {
                    x35Var = new x35();
                    n = x35Var;
                }
            }
            return x35Var;
        }
        return x35Var2;
    }

    public final void b(int i) {
        int i2 = 1;
        this.e = true;
        if (!this.j) {
            this.j = true;
            v93 v93Var = new v93(this, (byte) 1);
            try {
                a.b.getContentResolver().registerContentObserver(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, true, v93Var);
                a.b.getContentResolver().registerContentObserver(MediaStore.Video.Media.EXTERNAL_CONTENT_URI, true, v93Var);
            } catch (Exception e) {
                tk4.g(e, true);
            }
        }
        if (this.d == null && !this.f) {
            i2 = 2;
        }
        d(i2, i);
    }

    public final void c(w35 w35Var) {
        this.c.remove(w35Var);
    }

    public final void d(int i, int i2) {
        if (i2 != 0) {
            Integer valueOf = Integer.valueOf(i2);
            ArrayList arrayList = this.h;
            if (!arrayList.contains(valueOf)) {
                arrayList.add(Integer.valueOf(i2));
            }
        }
        this.g = Math.max(this.g, i);
        if (!this.f) {
            e();
        }
    }

    public final void e() {
        int i = this.g;
        if (i < 0) {
            return;
        }
        this.g = -1;
        ArrayList arrayList = this.h;
        int size = arrayList.size();
        int[] iArr = new int[size];
        for (int i2 = 0; i2 < size; i2++) {
            iArr[i2] = ((Integer) arrayList.get(i2)).intValue();
        }
        arrayList.clear();
        this.f = true;
        this.a.postRunnable(new fl7(this, i, this.d, (w35[]) this.c.toArray(new w35[0]), iArr, (byte) 15));
    }
}
