package defpackage;

import android.os.Environment;
import android.provider.MediaStore;
import java.util.ArrayList;
import org.telegram.messenger.a;
public final class wy4 {
    public static volatile wy4 n;
    public static final jj2 o = new jj2((byte) 2);
    public final xy4 b;
    public sy4 d;
    public boolean e;
    public boolean f;
    public boolean i;
    public boolean j;
    public final wz0 l;
    public volatile boolean m;
    public final xr3 a = new xr3("galleryStore", 10);
    public final ArrayList c = new ArrayList();
    public int g = -1;
    public final ArrayList h = new ArrayList();
    public final mn4 k = new mn4(this, (byte) 13);

    public wy4() {
        String str;
        ?? obj = new Object();
        obj.a = -1L;
        obj.b = -4611686018427387904L;
        this.l = obj;
        try {
            str = Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DCIM).getAbsolutePath() + "/Camera/";
        } catch (Exception e) {
            zf4.g(e, true);
            str = null;
        }
        this.b = new xy4(new u77(a.b), new ry4(wi6.M0(2131754284, null), wi6.M0(2131754277, null), wi6.M0(2131754272, null), wi6.M0(2131748860, null), o), str);
    }

    public static wy4 a() {
        wy4 wy4Var;
        wy4 wy4Var2 = n;
        if (wy4Var2 == null) {
            synchronized (wy4.class) {
                wy4Var = n;
                if (wy4Var == null) {
                    wy4Var = new wy4();
                    n = wy4Var;
                }
            }
            return wy4Var;
        }
        return wy4Var2;
    }

    public final void b(int i) {
        int i2 = 1;
        this.e = true;
        if (!this.j) {
            this.j = true;
            j73 j73Var = new j73(this, (byte) 1);
            try {
                a.b.getContentResolver().registerContentObserver(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, true, j73Var);
                a.b.getContentResolver().registerContentObserver(MediaStore.Video.Media.EXTERNAL_CONTENT_URI, true, j73Var);
            } catch (Exception e) {
                zf4.g(e, true);
            }
        }
        if (this.d == null && !this.f) {
            i2 = 2;
        }
        d(i2, i);
    }

    public final void c(vy4 vy4Var) {
        this.c.remove(vy4Var);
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
        this.a.postRunnable(new ef7(this, i, this.d, (vy4[]) this.c.toArray(new vy4[0]), iArr, (byte) 15));
    }
}
