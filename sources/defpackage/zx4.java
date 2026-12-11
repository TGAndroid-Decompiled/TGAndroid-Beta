package defpackage;

import android.os.Environment;
import android.provider.MediaStore;
import java.util.ArrayList;
import org.telegram.messenger.a;
public final class zx4 {
    public static volatile zx4 n;
    public static final xi2 o = new xi2((byte) 2);
    public final ay4 b;
    public vx4 d;
    public boolean e;
    public boolean f;
    public boolean i;
    public boolean j;
    public final a01 l;
    public volatile boolean m;
    public final dr3 a = new dr3("galleryStore", 10);
    public final ArrayList c = new ArrayList();
    public int g = -1;
    public final ArrayList h = new ArrayList();
    public final wk4 k = new wk4(this, (byte) 13);

    public zx4() {
        String str;
        ?? obj = new Object();
        obj.a = -1L;
        obj.b = -4611686018427387904L;
        this.l = obj;
        try {
            str = Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DCIM).getAbsolutePath() + "/Camera/";
        } catch (Exception e) {
            lf4.g(e, true);
            str = null;
        }
        this.b = new ay4(new q57(a.b), new ux4(jh6.M0(2131754284, null), jh6.M0(2131754277, null), jh6.M0(2131754272, null), jh6.M0(2131748918, null), o), str);
    }

    public static zx4 a() {
        zx4 zx4Var;
        zx4 zx4Var2 = n;
        if (zx4Var2 == null) {
            synchronized (zx4.class) {
                zx4Var = n;
                if (zx4Var == null) {
                    zx4Var = new zx4();
                    n = zx4Var;
                }
            }
            return zx4Var;
        }
        return zx4Var2;
    }

    public final void b(int i) {
        int i2 = 1;
        this.e = true;
        if (!this.j) {
            this.j = true;
            a73 a73Var = new a73(this, (byte) 1);
            try {
                a.b.getContentResolver().registerContentObserver(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, true, a73Var);
                a.b.getContentResolver().registerContentObserver(MediaStore.Video.Media.EXTERNAL_CONTENT_URI, true, a73Var);
            } catch (Exception e) {
                lf4.g(e, true);
            }
        }
        if (this.d == null && !this.f) {
            i2 = 2;
        }
        d(i2, i);
    }

    public final void c(yx4 yx4Var) {
        this.c.remove(yx4Var);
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
        this.a.postRunnable(new ad7(this, i, this.d, (yx4[]) this.c.toArray(new yx4[0]), iArr, (byte) 15));
    }
}
