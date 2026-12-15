package defpackage;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
public final class xt3 {
    public final int a;
    public final ArrayList b = new ArrayList();
    public boolean c;
    public boolean d;
    public boolean e;
    public boolean f;
    public File g;

    public xt3(int i) {
        this.a = i;
        if (!this.e && !this.f) {
            this.f = true;
            tt3 tt3Var = new tt3(this, (byte) 0);
            wl7 a0 = wl7.a0(i);
            a0.a.b(new mg7((Object) a0, true, (Object) tt3Var, (byte) 17));
        }
    }

    public final void a(wt3 wt3Var) {
        String str;
        StringBuilder sb;
        long j;
        int i = this.a;
        wl7 a0 = wl7.a0(i);
        StringBuilder sb2 = new StringBuilder("StoryDraft append ");
        sb2.append(wt3Var.a);
        sb2.append(" (edit=");
        sb2.append(wt3Var.G);
        if (wt3Var.G) {
            StringBuilder sb3 = new StringBuilder(", storyId=");
            sb3.append(wt3Var.H);
            sb3.append(", ");
            if (wt3Var.J != 0) {
                sb = new StringBuilder("documentId=");
                j = wt3Var.J;
            } else {
                sb = new StringBuilder("photoId=");
                j = wt3Var.K;
            }
            sb.append(j);
            sb3.append(sb.toString());
            sb3.append(", expireDate=");
            sb3.append(wt3Var.L);
            str = sb3.toString();
        } else {
            str = "";
        }
        sb2.append(str);
        sb2.append(", now=");
        sb2.append(System.currentTimeMillis());
        sb2.append(")");
        zf4.b(sb2.toString());
        a0.a.b(new vt3(a0, wt3Var, (byte) 1));
        ov7.f(i).k(ov7.D5, new Object[0]);
    }

    public final void b(whb whbVar) {
        ArrayList arrayList = new ArrayList(1);
        arrayList.add(whbVar);
        c(arrayList);
    }

    public final void c(ArrayList arrayList) {
        String str;
        StringBuilder sb;
        long j;
        if (arrayList != null) {
            ArrayList arrayList2 = new ArrayList();
            for (int i = 0; i < arrayList.size(); i++) {
                whb whbVar = (whb) arrayList.get(i);
                if (whbVar != null) {
                    StringBuilder sb2 = new StringBuilder("StoryDraft delete ");
                    sb2.append(whbVar.b);
                    sb2.append(" (edit=");
                    sb2.append(whbVar.g);
                    if (whbVar.g) {
                        StringBuilder sb3 = new StringBuilder(", storyId=");
                        sb3.append(whbVar.f);
                        sb3.append(", ");
                        if (whbVar.H != 0) {
                            sb = new StringBuilder("documentId=");
                            j = whbVar.H;
                        } else {
                            sb = new StringBuilder("photoId=");
                            j = whbVar.I;
                        }
                        sb.append(j);
                        sb3.append(sb.toString());
                        sb3.append(", expireDate=");
                        sb3.append(whbVar.J);
                        str = sb3.toString();
                    } else {
                        str = "";
                    }
                    sb2.append(str);
                    sb2.append(", now=");
                    sb2.append(System.currentTimeMillis());
                    sb2.append(")");
                    zf4.b(sb2.toString());
                    arrayList2.add(Long.valueOf(whbVar.b));
                    whbVar.i(true);
                }
            }
            if (arrayList2.isEmpty()) {
                return;
            }
            this.b.removeAll(arrayList);
            int i2 = this.a;
            wl7 a0 = wl7.a0(i2);
            a0.a.b(new z51(a0, arrayList2, (byte) 1));
            ov7.f(i2).k(ov7.D5, new Object[0]);
        }
    }

    public final void d(whb whbVar) {
        if (whbVar == null) {
            return;
        }
        e(whbVar);
        ArrayList arrayList = this.b;
        arrayList.remove(whbVar);
        if (!whbVar.w) {
            arrayList.add(0, whbVar);
        }
        wt3 wt3Var = new wt3(whbVar);
        int i = this.a;
        wl7 a0 = wl7.a0(i);
        a0.a.b(new vt3(a0, wt3Var, (byte) 0));
        ov7.f(i).k(ov7.D5, new Object[0]);
    }

    public final void e(whb whbVar) {
        String str;
        if (whbVar == null) {
            return;
        }
        if (whbVar.b == 0) {
            whbVar.b = Utilities.b.nextLong();
        }
        whbVar.d = System.currentTimeMillis();
        whbVar.c = true;
        boolean z = whbVar.M;
        File file = whbVar.L;
        if (z) {
            whbVar.L = f(file);
        } else if (file != null) {
            if (whbVar.K) {
                str = "mp4";
            } else {
                str = "jpg";
            }
            File w = whb.w(this.a, str);
            try {
                bm.E(whbVar.L, w);
                whbVar.L = f(w);
                whbVar.M = true;
            } catch (IOException e) {
                zf4.g(e, true);
            }
        }
        whbVar.Z0 = f(whbVar.Z0);
        whbVar.P0 = f(whbVar.P0);
        whbVar.O0 = f(whbVar.O0);
    }

    public final File f(File file) {
        if (file == null) {
            return null;
        }
        if (this.g == null) {
            File file2 = new File(uf4.A(4), "drafts");
            this.g = file2;
            if (!file2.exists()) {
                this.g.mkdir();
            }
        }
        if (!file.getAbsolutePath().startsWith(this.g.getAbsolutePath())) {
            File file3 = new File(this.g, file.getName());
            if (file.renameTo(file3)) {
                return file3;
            }
        }
        return file;
    }
}
