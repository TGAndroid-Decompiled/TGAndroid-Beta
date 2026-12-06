package defpackage;

import android.os.Environment;
import android.provider.MediaStore;
import java.util.ArrayList;
import org.telegram.messenger.a;
public final class xx4 {
    public static volatile xx4 n;
    public static final ti2 o = new ti2((byte) 2);
    public final yx4 b;
    public tx4 d;
    public boolean e;
    public boolean f;
    public boolean i;
    public boolean j;
    public final vz0 l;
    public volatile boolean m;
    public final br3 a = new br3("galleryStore", 10);
    public final ArrayList c = new ArrayList();
    public int g = -1;
    public final ArrayList h = new ArrayList();
    public final sk4 k = new sk4(this, (byte) 13);

    public xx4() {
        String str;
        ?? obj = new Object();
        obj.a = -1L;
        obj.b = -4611686018427387904L;
        this.l = obj;
        try {
            str = Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DCIM).getAbsolutePath() + "/Camera/";
        } catch (Exception e) {
            if4.g(e, true);
            str = null;
        }
        this.b = new yx4(new y47(a.b), new sx4(fg6.M0(2131754284, null), fg6.M0(2131754277, null), fg6.M0(2131754272, null), fg6.M0(2131748935, null), o), str);
    }

    public static xx4 a() {
        xx4 xx4Var;
        xx4 xx4Var2 = n;
        if (xx4Var2 == null) {
            synchronized (xx4.class) {
                xx4Var = n;
                if (xx4Var == null) {
                    xx4Var = new xx4();
                    n = xx4Var;
                }
            }
            return xx4Var;
        }
        return xx4Var2;
    }

    public final void b(int i) {
        int i2 = 1;
        this.e = true;
        if (!this.j) {
            this.j = true;
            w63 w63Var = new w63(this, (byte) 1);
            try {
                a.b.getContentResolver().registerContentObserver(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, true, w63Var);
                a.b.getContentResolver().registerContentObserver(MediaStore.Video.Media.EXTERNAL_CONTENT_URI, true, w63Var);
            } catch (Exception e) {
                if4.g(e, true);
            }
        }
        if (this.d == null && !this.f) {
            i2 = 2;
        }
        d(i2, i);
    }

    public final void c(wx4 wx4Var) {
        this.c.remove(wx4Var);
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
        this.a.postRunnable(new hc7(this, i, this.d, (wx4[]) this.c.toArray(new wx4[0]), iArr, (byte) 15));
    }
}
