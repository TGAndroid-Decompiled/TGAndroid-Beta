package defpackage;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
public final class zt3 {
    public final int a;
    public final ArrayList b = new ArrayList();
    public boolean c;
    public boolean d;
    public boolean e;
    public boolean f;
    public File g;

    public zt3(int i) {
        this.a = i;
        if (!this.e && !this.f) {
            this.f = true;
            vt3 vt3Var = new vt3(this, (byte) 0);
            zl7 a0 = zl7.a0(i);
            a0.a.b(new pg7((Object) a0, true, (Object) vt3Var, (byte) 17));
        }
    }

    public final void a(yt3 yt3Var) {
        String str;
        StringBuilder sb;
        long j;
        int i = this.a;
        zl7 a0 = zl7.a0(i);
        StringBuilder sb2 = new StringBuilder("StoryDraft append ");
        sb2.append(yt3Var.a);
        sb2.append(" (edit=");
        sb2.append(yt3Var.G);
        if (yt3Var.G) {
            StringBuilder sb3 = new StringBuilder(", storyId=");
            sb3.append(yt3Var.H);
            sb3.append(", ");
            if (yt3Var.J != 0) {
                sb = new StringBuilder("documentId=");
                j = yt3Var.J;
            } else {
                sb = new StringBuilder("photoId=");
                j = yt3Var.K;
            }
            sb.append(j);
            sb3.append(sb.toString());
            sb3.append(", expireDate=");
            sb3.append(yt3Var.L);
            str = sb3.toString();
        } else {
            str = "";
        }
        sb2.append(str);
        sb2.append(", now=");
        sb2.append(System.currentTimeMillis());
        sb2.append(")");
        bg4.b(sb2.toString());
        a0.a.b(new xt3(a0, yt3Var, (byte) 1));
        rv7.f(i).k(rv7.D5, new Object[0]);
    }

    public final void b(dib dibVar) {
        ArrayList arrayList = new ArrayList(1);
        arrayList.add(dibVar);
        c(arrayList);
    }

    public final void c(ArrayList arrayList) {
        String str;
        StringBuilder sb;
        long j;
        if (arrayList != null) {
            ArrayList arrayList2 = new ArrayList();
            for (int i = 0; i < arrayList.size(); i++) {
                dib dibVar = (dib) arrayList.get(i);
                if (dibVar != null) {
                    StringBuilder sb2 = new StringBuilder("StoryDraft delete ");
                    sb2.append(dibVar.b);
                    sb2.append(" (edit=");
                    sb2.append(dibVar.g);
                    if (dibVar.g) {
                        StringBuilder sb3 = new StringBuilder(", storyId=");
                        sb3.append(dibVar.f);
                        sb3.append(", ");
                        if (dibVar.H != 0) {
                            sb = new StringBuilder("documentId=");
                            j = dibVar.H;
                        } else {
                            sb = new StringBuilder("photoId=");
                            j = dibVar.I;
                        }
                        sb.append(j);
                        sb3.append(sb.toString());
                        sb3.append(", expireDate=");
                        sb3.append(dibVar.J);
                        str = sb3.toString();
                    } else {
                        str = "";
                    }
                    sb2.append(str);
                    sb2.append(", now=");
                    sb2.append(System.currentTimeMillis());
                    sb2.append(")");
                    bg4.b(sb2.toString());
                    arrayList2.add(Long.valueOf(dibVar.b));
                    dibVar.i(true);
                }
            }
            if (arrayList2.isEmpty()) {
                return;
            }
            this.b.removeAll(arrayList);
            int i2 = this.a;
            zl7 a0 = zl7.a0(i2);
            a0.a.b(new z51(a0, arrayList2, (byte) 1));
            rv7.f(i2).k(rv7.D5, new Object[0]);
        }
    }

    public final void d(dib dibVar) {
        if (dibVar == null) {
            return;
        }
        e(dibVar);
        ArrayList arrayList = this.b;
        arrayList.remove(dibVar);
        if (!dibVar.w) {
            arrayList.add(0, dibVar);
        }
        yt3 yt3Var = new yt3(dibVar);
        int i = this.a;
        zl7 a0 = zl7.a0(i);
        a0.a.b(new xt3(a0, yt3Var, (byte) 0));
        rv7.f(i).k(rv7.D5, new Object[0]);
    }

    public final void e(dib dibVar) {
        String str;
        if (dibVar == null) {
            return;
        }
        if (dibVar.b == 0) {
            dibVar.b = Utilities.b.nextLong();
        }
        dibVar.d = System.currentTimeMillis();
        dibVar.c = true;
        boolean z = dibVar.M;
        File file = dibVar.L;
        if (z) {
            dibVar.L = f(file);
        } else if (file != null) {
            if (dibVar.K) {
                str = "mp4";
            } else {
                str = "jpg";
            }
            File w = dib.w(this.a, str);
            try {
                bm.E(dibVar.L, w);
                dibVar.L = f(w);
                dibVar.M = true;
            } catch (IOException e) {
                bg4.g(e, true);
            }
        }
        dibVar.Z0 = f(dibVar.Z0);
        dibVar.P0 = f(dibVar.P0);
        dibVar.O0 = f(dibVar.O0);
    }

    public final File f(File file) {
        if (file == null) {
            return null;
        }
        if (this.g == null) {
            File file2 = new File(wf4.A(4), "drafts");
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
