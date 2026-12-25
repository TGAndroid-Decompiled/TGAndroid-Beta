package defpackage;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
public final class vx3 {
    public final int a;
    public final ArrayList b = new ArrayList();
    public boolean c;
    public boolean d;
    public boolean e;
    public boolean f;
    public File g;

    public vx3(int i) {
        this.a = i;
        if (!this.e && !this.f) {
            this.f = true;
            rx3 rx3Var = new rx3(this, (byte) 0);
            qs7 a0 = qs7.a0(i);
            a0.a.b(new jn7((Object) a0, true, (Object) rx3Var, (byte) 18));
        }
    }

    public final void a(ux3 ux3Var) {
        String str;
        StringBuilder sb;
        long j;
        int i = this.a;
        qs7 a0 = qs7.a0(i);
        StringBuilder sb2 = new StringBuilder("StoryDraft append ");
        sb2.append(ux3Var.a);
        sb2.append(" (edit=");
        sb2.append(ux3Var.G);
        if (ux3Var.G) {
            StringBuilder sb3 = new StringBuilder(", storyId=");
            sb3.append(ux3Var.H);
            sb3.append(", ");
            if (ux3Var.J != 0) {
                sb = new StringBuilder("documentId=");
                j = ux3Var.J;
            } else {
                sb = new StringBuilder("photoId=");
                j = ux3Var.K;
            }
            sb.append(j);
            sb3.append(sb.toString());
            sb3.append(", expireDate=");
            sb3.append(ux3Var.L);
            str = sb3.toString();
        } else {
            str = "";
        }
        sb2.append(str);
        sb2.append(", now=");
        sb2.append(System.currentTimeMillis());
        sb2.append(")");
        rk4.b(sb2.toString());
        a0.a.b(new tx3(a0, ux3Var, (byte) 1));
        v28.f(i).k(v28.H5, new Object[0]);
    }

    public final void b(crb crbVar) {
        ArrayList arrayList = new ArrayList(1);
        arrayList.add(crbVar);
        c(arrayList);
    }

    public final void c(ArrayList arrayList) {
        String str;
        StringBuilder sb;
        long j;
        if (arrayList != null) {
            ArrayList arrayList2 = new ArrayList();
            for (int i = 0; i < arrayList.size(); i++) {
                crb crbVar = (crb) arrayList.get(i);
                if (crbVar != null) {
                    StringBuilder sb2 = new StringBuilder("StoryDraft delete ");
                    sb2.append(crbVar.b);
                    sb2.append(" (edit=");
                    sb2.append(crbVar.g);
                    if (crbVar.g) {
                        StringBuilder sb3 = new StringBuilder(", storyId=");
                        sb3.append(crbVar.f);
                        sb3.append(", ");
                        if (crbVar.H != 0) {
                            sb = new StringBuilder("documentId=");
                            j = crbVar.H;
                        } else {
                            sb = new StringBuilder("photoId=");
                            j = crbVar.I;
                        }
                        sb.append(j);
                        sb3.append(sb.toString());
                        sb3.append(", expireDate=");
                        sb3.append(crbVar.J);
                        str = sb3.toString();
                    } else {
                        str = "";
                    }
                    sb2.append(str);
                    sb2.append(", now=");
                    sb2.append(System.currentTimeMillis());
                    sb2.append(")");
                    rk4.b(sb2.toString());
                    arrayList2.add(Long.valueOf(crbVar.b));
                    crbVar.i(true);
                }
            }
            if (arrayList2.isEmpty()) {
                return;
            }
            this.b.removeAll(arrayList);
            int i2 = this.a;
            qs7 a0 = qs7.a0(i2);
            a0.a.b(new o71(a0, arrayList2, (byte) 1));
            v28.f(i2).k(v28.H5, new Object[0]);
        }
    }

    public final void d(crb crbVar) {
        if (crbVar == null) {
            return;
        }
        e(crbVar);
        ArrayList arrayList = this.b;
        arrayList.remove(crbVar);
        if (!crbVar.w) {
            arrayList.add(0, crbVar);
        }
        ux3 ux3Var = new ux3(crbVar);
        int i = this.a;
        qs7 a0 = qs7.a0(i);
        a0.a.b(new tx3(a0, ux3Var, (byte) 0));
        v28.f(i).k(v28.H5, new Object[0]);
    }

    public final void e(crb crbVar) {
        String str;
        if (crbVar == null) {
            return;
        }
        if (crbVar.b == 0) {
            crbVar.b = Utilities.b.nextLong();
        }
        crbVar.d = System.currentTimeMillis();
        crbVar.c = true;
        boolean z = crbVar.M;
        File file = crbVar.L;
        if (z) {
            crbVar.L = f(file);
        } else if (file != null) {
            if (crbVar.K) {
                str = "mp4";
            } else {
                str = "jpg";
            }
            File w = crb.w(this.a, str);
            try {
                cn.E(crbVar.L, w);
                crbVar.L = f(w);
                crbVar.M = true;
            } catch (IOException e) {
                rk4.g(e, true);
            }
        }
        crbVar.Z0 = f(crbVar.Z0);
        crbVar.P0 = f(crbVar.P0);
        crbVar.O0 = f(crbVar.O0);
    }

    public final File f(File file) {
        if (file == null) {
            return null;
        }
        if (this.g == null) {
            File file2 = new File(mk4.B(4), "drafts");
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
