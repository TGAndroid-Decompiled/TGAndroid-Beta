package defpackage;

import android.text.Editable;
import java.io.File;
import java.util.List;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
import org.telegram.ui.PhotoViewer;
public final class y52 implements Runnable {
    public final byte a = 0;
    public final int b;
    public final byte c;
    public final Object d;
    public final Object e;
    public final Object f;
    public final Object h;

    public y52(sp5 sp5Var, File file, String str, int i, Object obj, int i2) {
        this.d = sp5Var;
        this.e = file;
        this.f = str;
        this.b = i;
        this.h = obj;
        this.c = i2;
    }

    @Override
    public final void run() {
        byte b;
        ov1 ov1Var;
        boolean z;
        fe4 F;
        int i;
        byte b2 = this.a;
        a87 a87Var = null;
        Object obj = this.h;
        Object obj2 = this.f;
        Object obj3 = this.e;
        Object obj4 = this.d;
        switch (b2) {
            case 0:
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = (ChatAttachAlertPhotoLayout) obj4;
                e eVar = (e) obj3;
                List list = (List) obj2;
                ov1 ov1Var2 = (ov1) obj;
                boolean z2 = ChatAttachAlertPhotoLayout.J1;
                j22 j22Var = chatAttachAlertPhotoLayout.d;
                if (j22Var.G0 && !j22Var.H0) {
                    PhotoViewer.r0().T1(null, eVar, null);
                    PhotoViewer r0 = PhotoViewer.r0();
                    r0.h = 0;
                    r0.n = false;
                    b = 3;
                } else {
                    b = this.c;
                }
                if (j22Var.I0) {
                    b = 13;
                }
                byte b3 = b;
                PhotoViewer r02 = PhotoViewer.r0();
                i62 i62Var = chatAttachAlertPhotoLayout.w1;
                if (j22Var.I0) {
                    ov1Var = null;
                } else {
                    ov1Var = ov1Var2;
                }
                r02.o1(list, this.b, b3, false, i62Var, ov1Var);
                PhotoViewer.r0().G1(j22Var.R0);
                if (j22Var.G0 && !j22Var.H0) {
                    PhotoViewer.r0().P = false;
                } else if (j22Var.Z1 != 0) {
                    PhotoViewer.r0().P = true;
                    PhotoViewer r03 = PhotoViewer.r0();
                    if (j22Var.a2 != null) {
                        z = true;
                    } else {
                        z = false;
                    }
                    r03.Q = z;
                }
                if (j22Var.H0) {
                    PhotoViewer.r0().V(null, null, false, j22Var.K0);
                }
                if (ChatAttachAlertPhotoLayout.i0()) {
                    PhotoViewer r04 = PhotoViewer.r0();
                    Editable text = j22Var.j0().getText();
                    r04.v7 = true;
                    r04.w7 = text;
                    r04.J1(null, text, false, false);
                    r04.E2(null);
                    return;
                }
                return;
            default:
                sp5 sp5Var = (sp5) obj4;
                File file = (File) obj3;
                String str = (String) obj2;
                sp5Var.getClass();
                int i2 = this.b;
                if (file != null && ((str.endsWith(".mp4") || str.endsWith(".jpg")) && (F = vd4.F(obj)) != null)) {
                    if (obj instanceof a87) {
                        a87Var = (a87) obj;
                    }
                    long j = F.a;
                    if (j >= 0) {
                        i = 1;
                    } else if (ae2.V(fg7.s1(i2).M0(Long.valueOf(-j)))) {
                        i = 4;
                    } else {
                        i = 2;
                    }
                    if (b4f.d(i, F, a87Var, i2)) {
                        gl.e(file.toString());
                    }
                }
                nr7.f(i2).k(143, str, file);
                iq5 iq5Var = sp5Var.b;
                iq5Var.s.c(new ew2((byte) 1, this.c, file, iq5Var, str));
                return;
        }
    }

    public y52(ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout, int i, e eVar, List list, int i2, ov1 ov1Var) {
        this.d = chatAttachAlertPhotoLayout;
        this.c = i;
        this.e = eVar;
        this.f = list;
        this.b = i2;
        this.h = ov1Var;
    }
}
