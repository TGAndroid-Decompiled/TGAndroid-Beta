package defpackage;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
public final class xx3 {
    public final int a;
    public final ArrayList b = new ArrayList();
    public boolean c;
    public boolean d;
    public boolean e;
    public boolean f;
    public File g;

    public xx3(int i) {
        this.a = i;
        if (!this.e && !this.f) {
            this.f = true;
            tx3 tx3Var = new tx3(this, (byte) 0);
            et7 a0 = et7.a0(i);
            a0.a.b(new xn7((Object) a0, true, (Object) tx3Var, (byte) 18));
        }
    }

    public final void a(wx3 wx3Var) {
        String str;
        StringBuilder sb;
        long j;
        int i = this.a;
        et7 a0 = et7.a0(i);
        StringBuilder sb2 = new StringBuilder("StoryDraft append ");
        sb2.append(wx3Var.a);
        sb2.append(" (edit=");
        sb2.append(wx3Var.G);
        if (wx3Var.G) {
            StringBuilder sb3 = new StringBuilder(", storyId=");
            sb3.append(wx3Var.H);
            sb3.append(", ");
            if (wx3Var.J != 0) {
                sb = new StringBuilder("documentId=");
                j = wx3Var.J;
            } else {
                sb = new StringBuilder("photoId=");
                j = wx3Var.K;
            }
            sb.append(j);
            sb3.append(sb.toString());
            sb3.append(", expireDate=");
            sb3.append(wx3Var.L);
            str = sb3.toString();
        } else {
            str = "";
        }
        sb2.append(str);
        sb2.append(", now=");
        sb2.append(System.currentTimeMillis());
        sb2.append(")");
        tk4.b(sb2.toString());
        a0.a.b(new vx3(a0, wx3Var, (byte) 1));
        j38.f(i).k(j38.H5, new Object[0]);
    }

    public final void b(bsb bsbVar) {
        ArrayList arrayList = new ArrayList(1);
        arrayList.add(bsbVar);
        c(arrayList);
    }

    public final void c(ArrayList arrayList) {
        String str;
        StringBuilder sb;
        long j;
        if (arrayList != null) {
            ArrayList arrayList2 = new ArrayList();
            for (int i = 0; i < arrayList.size(); i++) {
                bsb bsbVar = (bsb) arrayList.get(i);
                if (bsbVar != null) {
                    StringBuilder sb2 = new StringBuilder("StoryDraft delete ");
                    sb2.append(bsbVar.b);
                    sb2.append(" (edit=");
                    sb2.append(bsbVar.g);
                    if (bsbVar.g) {
                        StringBuilder sb3 = new StringBuilder(", storyId=");
                        sb3.append(bsbVar.f);
                        sb3.append(", ");
                        if (bsbVar.H != 0) {
                            sb = new StringBuilder("documentId=");
                            j = bsbVar.H;
                        } else {
                            sb = new StringBuilder("photoId=");
                            j = bsbVar.I;
                        }
                        sb.append(j);
                        sb3.append(sb.toString());
                        sb3.append(", expireDate=");
                        sb3.append(bsbVar.J);
                        str = sb3.toString();
                    } else {
                        str = "";
                    }
                    sb2.append(str);
                    sb2.append(", now=");
                    sb2.append(System.currentTimeMillis());
                    sb2.append(")");
                    tk4.b(sb2.toString());
                    arrayList2.add(Long.valueOf(bsbVar.b));
                    bsbVar.i(true);
                }
            }
            if (arrayList2.isEmpty()) {
                return;
            }
            this.b.removeAll(arrayList);
            int i2 = this.a;
            et7 a0 = et7.a0(i2);
            a0.a.b(new q71(a0, arrayList2, (byte) 1));
            j38.f(i2).k(j38.H5, new Object[0]);
        }
    }

    public final void d(bsb bsbVar) {
        if (bsbVar == null) {
            return;
        }
        e(bsbVar);
        ArrayList arrayList = this.b;
        arrayList.remove(bsbVar);
        if (!bsbVar.w) {
            arrayList.add(0, bsbVar);
        }
        wx3 wx3Var = new wx3(bsbVar);
        int i = this.a;
        et7 a0 = et7.a0(i);
        a0.a.b(new vx3(a0, wx3Var, (byte) 0));
        j38.f(i).k(j38.H5, new Object[0]);
    }

    public final void e(bsb bsbVar) {
        String str;
        if (bsbVar == null) {
            return;
        }
        if (bsbVar.b == 0) {
            bsbVar.b = Utilities.b.nextLong();
        }
        bsbVar.d = System.currentTimeMillis();
        bsbVar.c = true;
        boolean z = bsbVar.M;
        File file = bsbVar.L;
        if (z) {
            bsbVar.L = f(file);
        } else if (file != null) {
            if (bsbVar.K) {
                str = "mp4";
            } else {
                str = "jpg";
            }
            File w = bsb.w(this.a, str);
            try {
                cn.E(bsbVar.L, w);
                bsbVar.L = f(w);
                bsbVar.M = true;
            } catch (IOException e) {
                tk4.g(e, true);
            }
        }
        bsbVar.Z0 = f(bsbVar.Z0);
        bsbVar.P0 = f(bsbVar.P0);
        bsbVar.O0 = f(bsbVar.O0);
    }

    public final File f(File file) {
        if (file == null) {
            return null;
        }
        if (this.g == null) {
            File file2 = new File(ok4.B(4), "drafts");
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
