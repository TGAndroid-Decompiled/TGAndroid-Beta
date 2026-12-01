package defpackage;

import android.app.Activity;
import android.app.Dialog;
import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.PorterDuff;
import android.graphics.drawable.BitmapDrawable;
import android.net.Uri;
import android.os.Build;
import android.util.Pair;
import androidx.core.content.FileProvider;
import j$.util.Objects;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.a;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
import org.telegram.ui.PhotoViewer;
public final class yq5 implements gr7 {
    public z77 E;
    public String F;
    public boolean G;
    public boolean I;
    public final boolean J;
    public TLRPC.User M;
    public TLRPC.InputFile N;
    public TLRPC.InputFile O;
    public TLRPC.VideoSize P;
    public double Q;
    public final boolean R;
    public boolean S;
    public boolean T;
    public boolean U;
    public byte V;
    public final byte W;
    public float X;
    public e a;
    public xq5 b;
    public j22 c;
    public String f;
    public TLRPC.PhotoSize h;
    public TLRPC.PhotoSize n;
    public Bitmap r;
    public boolean s;
    public String w;
    public String x;
    public String y;
    public final int d = yfc.t0;
    public boolean H = true;
    public boolean K = true;
    public boolean L = true;
    public final ImageReceiver e = new ImageReceiver(null);

    public yq5(int i, boolean z, boolean z2) {
        this.R = z;
        this.J = z2;
        this.W = i;
    }

    public final void a() {
        this.U = true;
        String str = this.w;
        int i = this.d;
        if (str != null) {
            ud4.H(i).b(this.w, false);
        }
        if (this.x != null) {
            ud4.H(i).b(this.x, false);
        }
        xq5 xq5Var = this.b;
        if (xq5Var != null) {
            xq5Var.T();
        }
    }

    public final void b() {
        this.w = null;
        this.x = null;
        this.y = null;
        this.E = null;
        if (this.G) {
            this.e.g0(null);
            this.a = null;
            this.b = null;
        }
    }

    public final void c() {
        this.U = false;
        if (this.w == null && this.x == null && this.E == null) {
            this.a = null;
            this.b = null;
        } else {
            this.G = true;
        }
        j22 j22Var = this.c;
        if (j22Var != null) {
            j22Var.d();
            this.c.C0();
        }
    }

    public final void d() {
        byte b;
        ig0 ig0Var;
        boolean z;
        e eVar = this.a;
        if (eVar != null && eVar.getParentActivity() != null) {
            j22 j22Var = this.c;
            if (j22Var == null) {
                j22 j22Var2 = new j22(this.a.getParentActivity(), this.a, this.S, this.T);
                this.c = j22Var2;
                if (this.R) {
                    b = 2;
                } else {
                    b = 1;
                }
                xq5 xq5Var = this.b;
                if (xq5Var != null && xq5Var.x()) {
                    xq5 xq5Var2 = this.b;
                    Objects.requireNonNull(xq5Var2);
                    ig0Var = new ig0(xq5Var2, (byte) 3);
                } else {
                    ig0Var = null;
                }
                j22Var2.Z1 = b;
                j22Var2.a2 = ig0Var;
                j22Var2.b2 = false;
                x12 x12Var = j22Var2.H1;
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = j22Var2.p1;
                if (x12Var == null || x12Var == chatAttachAlertPhotoLayout) {
                    j22Var2.B2.setVisibility(8);
                }
                byte b2 = j22Var2.Z1;
                qx0 qx0Var = j22Var2.v2;
                if (b2 == 2) {
                    qx0Var.setText(ue6.M0(2131752078, null));
                } else {
                    qx0Var.setText(ue6.M0(2131752080, null));
                }
                if (chatAttachAlertPhotoLayout != null) {
                    j22 j22Var3 = chatAttachAlertPhotoLayout.d;
                    if (j22Var3.Z1 != 0 && !j22Var3.G0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    chatAttachAlertPhotoLayout.v1 = z;
                }
                j22Var = this.c;
                j22Var.d3 = new uq5(this);
                j22Var.V0 = this;
            }
            qx0 qx0Var2 = j22Var.v2;
            byte b3 = this.V;
            if (b3 == 1) {
                qx0Var2.setText(ue6.a0("SetPhotoFor", null, 2131745238, this.M.first_name));
            } else if (b3 == 2) {
                qx0Var2.setText(ue6.a0("SuggestPhotoFor", null, 2131744051, this.M.first_name));
            }
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        xq5 xq5Var;
        e eVar;
        String str;
        int i3 = kr7.W1;
        int i4 = kr7.V1;
        int i5 = this.d;
        int i6 = kr7.U1;
        if (i != i6 && i != i4) {
            if (i == i3) {
                String str2 = (String) objArr[0];
                if (this.E != null) {
                    str = this.x;
                } else {
                    str = this.w;
                }
                if (this.b != null && str2.equals(str)) {
                    float min = Math.min(1.0f, ((float) ((Long) objArr[1]).longValue()) / ((float) ((Long) objArr[2]).longValue()));
                    xq5 xq5Var2 = this.b;
                    this.X = min;
                    xq5Var2.H(min);
                    return;
                }
                return;
            }
            int i7 = kr7.S1;
            int i8 = kr7.R1;
            int i9 = kr7.Z1;
            int i10 = kr7.Y1;
            if (i != i10 && i != i9 && i != i8 && i != i7) {
                int i11 = kr7.c2;
                int i12 = kr7.b2;
                int i13 = kr7.a2;
                if (i == i11) {
                    if (((z77) objArr[0]) == this.E && this.a != null) {
                        kr7.f(i5).n(this, i13);
                        kr7.f(i5).n(this, i11);
                        kr7.f(i5).n(this, i12);
                        b();
                        return;
                    }
                    return;
                } else if (i == i12) {
                    if (((z77) objArr[0]) == this.E && this.a != null) {
                        String str3 = (String) objArr[1];
                        long longValue = ((Long) objArr[2]).longValue();
                        long longValue2 = ((Long) objArr[3]).longValue();
                        this.a.getFileLoader().o(str3, false, longValue, longValue2, null);
                        if (longValue2 != 0) {
                            double longValue3 = ((Long) objArr[5]).longValue() / 1000000.0d;
                            double d = this.Q;
                            if (d > longValue3) {
                                this.Q = longValue3;
                            } else {
                                longValue3 = d;
                            }
                            Bitmap r = kca.r(str3, (long) (longValue3 * 1000.0d), null, true);
                            if (r != null) {
                                ud4.H(i5);
                                File L = ud4.L(this.n, null, true, true);
                                if (L != null) {
                                    if (r11.a) {
                                        zd4.d("delete file " + L);
                                    }
                                    L.delete();
                                }
                                ud4.H(i5);
                                File L2 = ud4.L(this.h, null, true, true);
                                if (L2 != null) {
                                    if (r11.a) {
                                        zd4.d("delete file " + L2);
                                    }
                                    L2.delete();
                                }
                                this.h = hq5.T(r, 800.0f, 800.0f, 80, 320, 320);
                                TLRPC.PhotoSize T = hq5.T(r, 150.0f, 150.0f, 80, 150, 150);
                                this.n = T;
                                if (T != null) {
                                    try {
                                        ud4.H(i5);
                                        Bitmap decodeFile = BitmapFactory.decodeFile(ud4.L(this.n, null, true, true).getAbsolutePath());
                                        hq5.z().K(new BitmapDrawable(decodeFile), this.n.location.volume_id + "_" + this.n.location.local_id + "@50_50", true);
                                    } catch (Throwable unused) {
                                    }
                                }
                            }
                            kr7.f(i5).n(this, i13);
                            kr7.f(i5).n(this, i11);
                            kr7.f(i5).n(this, i12);
                            this.y = str3;
                            this.x = str3;
                            this.E = null;
                            return;
                        }
                        return;
                    }
                    return;
                } else if (i == i13 && ((z77) objArr[0]) == this.E && (eVar = this.a) != null) {
                    this.x = (String) objArr[1];
                    eVar.getFileLoader().i0(this.x, false, false, (int) this.E.r0.q, 33554432, false);
                    return;
                } else {
                    return;
                }
            }
            this.X = 1.0f;
            if (((String) objArr[0]).equals(this.w)) {
                kr7.f(i5).n(this, i10);
                kr7.f(i5).n(this, i9);
                kr7.f(i5).n(this, i8);
                kr7.f(i5).n(this, i7);
                this.w = null;
                if (i != i10 && i != i8) {
                    this.e.g0(null);
                    xq5 xq5Var3 = this.b;
                    if (xq5Var3 != null) {
                        xq5Var3.T();
                        return;
                    }
                    return;
                }
                r(false, hq5.G(this.F, null, 800.0f, 800.0f, true), null);
                return;
            }
            return;
        }
        String str4 = (String) objArr[0];
        if (str4.equals(this.w)) {
            this.w = null;
            if (i == i6) {
                this.N = (TLRPC.InputFile) objArr[1];
            }
        } else if (str4.equals(this.x)) {
            this.x = null;
            if (i == i6) {
                this.O = (TLRPC.InputFile) objArr[1];
            }
        } else {
            return;
        }
        if (this.w == null && this.x == null && this.E == null) {
            kr7.f(i5).n(this, i6);
            kr7.f(i5).n(this, i3);
            kr7.f(i5).n(this, i4);
            if (i == i6 && (xq5Var = this.b) != null) {
                xq5Var.U(this.N, this.O, this.Q, this.y, this.h, this.n, this.s, this.P);
            }
            b();
        }
    }

    public final void e(ArrayList arrayList, boolean z) {
        z77 z77Var;
        boolean z2;
        Bitmap G;
        if (!arrayList.isEmpty()) {
            jca jcaVar = (jca) arrayList.get(0);
            Bitmap bitmap = null;
            if ((jcaVar.o || jcaVar.k != null) && !jcaVar.p) {
                TLRPC.TL_message tL_message = new TLRPC.TL_message();
                tL_message.id = 0;
                tL_message.message = "";
                tL_message.media = new TLRPC.TL_messageMediaEmpty();
                tL_message.action = new TLRPC.TL_messageActionEmpty();
                tL_message.dialog_id = 0L;
                z77Var = new z77(yfc.t0, tL_message, false, false);
                z77Var.k.attachPath = new File(ud4.A(4), sja.p() + "_avatar.mp4").getAbsolutePath();
                z77Var.r0 = jcaVar.k;
                z77Var.s = jcaVar.v;
                bitmap = hq5.G(jcaVar.e, null, 800.0f, 800.0f, true);
            } else {
                String str = jcaVar.c;
                if (str != null) {
                    G = hq5.G(str, null, 800.0f, 800.0f, true);
                } else {
                    vr6 vr6Var = jcaVar.l;
                    if (vr6Var != null) {
                        TLRPC.Photo photo = vr6Var.K;
                        ImageReceiver imageReceiver = this.e;
                        int i = this.d;
                        if (photo != null) {
                            TLRPC.PhotoSize x = ud4.x(photo.sizes, gl.Z0(false), false, null, false);
                            if (x != null) {
                                ud4.H(i);
                                File L = ud4.L(x, null, true, true);
                                this.F = L.getAbsolutePath();
                                if (!L.exists()) {
                                    ud4.H(i);
                                    L = ud4.L(x, null, false, true);
                                    if (!L.exists()) {
                                        L = null;
                                    }
                                }
                                if (L != null) {
                                    G = hq5.G(L.getAbsolutePath(), null, 800.0f, 800.0f, true);
                                } else {
                                    kr7.f(i).a(this, kr7.Y1);
                                    kr7.f(i).a(this, kr7.Z1);
                                    this.w = ud4.s(null, x.location);
                                    imageReceiver.d0(iq5.i(x, jcaVar.l.K), null, null, "jpg", null, 1);
                                }
                            }
                            G = null;
                        } else if (vr6Var.C != null) {
                            File file = new File(ud4.A(4), Utilities.a(jcaVar.l.C) + "." + hq5.x(jcaVar.l.C, "jpg"));
                            this.F = file.getAbsolutePath();
                            if (file.exists() && file.length() != 0) {
                                G = hq5.G(file.getAbsolutePath(), null, 800.0f, 800.0f, true);
                            } else {
                                this.w = jcaVar.l.C;
                                kr7.f(i).a(this, kr7.R1);
                                kr7.f(i).a(this, kr7.S1);
                                imageReceiver.e0(jcaVar.l.C, null, null, "jpg", 1L);
                            }
                        }
                    }
                    z2 = z;
                    z77Var = null;
                    r(z2, bitmap, z77Var);
                }
                z77Var = null;
                bitmap = G;
            }
            z2 = z;
            r(z2, bitmap, z77Var);
        }
    }

    public final boolean f(Dialog dialog) {
        j22 j22Var = this.c;
        if (j22Var == null || dialog != j22Var) {
            return false;
        }
        j22Var.p1.p0(false);
        this.c.d();
        this.c.p1.v0(true);
        return true;
    }

    public final boolean g() {
        if (this.w == null && this.x == null && this.E == null) {
            return false;
        }
        return true;
    }

    public final void h(int i, int i2, Intent intent) {
        if (i2 == -1) {
            if (i != 0 && i != 2) {
                if (i == 13) {
                    this.a.getParentActivity().overridePendingTransition(2130771980, 2130771981);
                    PhotoViewer.r0().T1(null, this.a, null);
                    o(this.f, null, gl.O0(this.f), false);
                    gl.e(this.f);
                    this.f = null;
                    return;
                } else if (i == 14) {
                    if (intent != null && intent.getData() != null) {
                        gl.d3(new tj5(this, intent.getData(), (byte) 9));
                        return;
                    }
                    return;
                } else if (i == 15) {
                    p(this.f, null, true);
                    gl.e(this.f);
                    this.f = null;
                    return;
                } else {
                    return;
                }
            }
            d();
            j22 j22Var = this.c;
            if (j22Var != null) {
                j22Var.p1.z0(i, intent, this.f);
            }
            this.f = null;
        }
    }

    public final void i() {
        j22 j22Var = this.c;
        if (j22Var != null) {
            j22Var.F0();
        }
    }

    public final void j(int i, String[] strArr, int[] iArr) {
        j22 j22Var = this.c;
        if (j22Var != null) {
            if (i == 17) {
                j22Var.p1.j0(false);
                this.c.p1.n0();
            } else if (i == 4) {
                j22Var.p1.n0();
            }
        }
    }

    public final void k() {
        j22 j22Var = this.c;
        if (j22Var != null) {
            j22Var.G0();
        }
    }

    public final void l() {
        e eVar = this.a;
        if (eVar != null && eVar.getParentActivity() != null) {
            try {
                if (this.a.getParentActivity().checkSelfPermission("android.permission.CAMERA") != 0) {
                    this.a.getParentActivity().requestPermissions(new String[]{"android.permission.CAMERA"}, 20);
                    return;
                }
                Intent intent = new Intent("android.media.action.IMAGE_CAPTURE");
                File r0 = gl.r0(null, false);
                if (r0 != null) {
                    if (Build.VERSION.SDK_INT >= 24) {
                        Activity parentActivity = this.a.getParentActivity();
                        a.d();
                        intent.putExtra("output", FileProvider.c(parentActivity, "org.telegram.messenger.beta.provider", r0));
                        intent.addFlags(2);
                        intent.addFlags(1);
                    } else {
                        intent.putExtra("output", Uri.fromFile(r0));
                    }
                    this.f = r0.getAbsolutePath();
                }
                this.a.startActivityForResult(intent, 13);
            } catch (Exception e) {
                zd4.g(e, true);
            }
        }
    }

    public final void m() {
        int i;
        e eVar = this.a;
        if (eVar == null) {
            return;
        }
        Activity parentActivity = eVar.getParentActivity();
        if (Build.VERSION.SDK_INT >= 33 && parentActivity != null) {
            if (parentActivity.checkSelfPermission("android.permission.READ_MEDIA_IMAGES") != 0 || parentActivity.checkSelfPermission("android.permission.READ_MEDIA_VIDEO") != 0) {
                parentActivity.requestPermissions(new String[]{"android.permission.READ_MEDIA_IMAGES", "android.permission.READ_MEDIA_VIDEO"}, 151);
                return;
            }
        } else if (parentActivity != null && parentActivity.checkSelfPermission("android.permission.READ_EXTERNAL_STORAGE") != 0) {
            parentActivity.requestPermissions(new String[]{"android.permission.READ_EXTERNAL_STORAGE"}, 151);
            return;
        }
        if (this.R) {
            i = 3;
        } else {
            i = 1;
        }
        cc8 cc8Var = new cc8(i, false, false, null);
        cc8Var.F = this.K;
        cc8Var.Y = new sq3(this);
        this.a.presentFragment(cc8Var);
    }

    public final void n(boolean z, Runnable runnable, DialogInterface.OnDismissListener onDismissListener, int i) {
        sx0 sx0Var;
        e eVar = this.a;
        if (eVar != null && eVar.getParentActivity() != null) {
            this.U = false;
            this.V = i;
            boolean z2 = this.H;
            e eVar2 = this.a;
            if (z2) {
                if (eVar2 != null && eVar2.getParentActivity() != null) {
                    d();
                    j22 j22Var = this.c;
                    j22Var.Y2 = this.I;
                    j22Var.X0(1, false);
                    this.c.p1.getClass();
                    ChatAttachAlertPhotoLayout.x0();
                    this.c.v0();
                    j22 j22Var2 = this.c;
                    j22Var2.R = onDismissListener;
                    byte b = this.V;
                    if (b != 0) {
                        j22Var2.R0 = new wq5(b, this.M);
                    }
                    this.a.showDialog(j22Var2);
                    return;
                }
                return;
            }
            yx0 i2 = vo8.i(eVar2.getParentActivity(), false, 1, null);
            if (i == 1) {
                i2.O = ue6.a0("SetPhotoFor", null, 2131745238, this.M.first_name);
                i2.P = true;
            } else if (i == 2) {
                i2.O = ue6.a0("SuggestPhotoFor", null, 2131744051, this.M.first_name);
                i2.P = true;
            } else {
                i2.O = ue6.M0(2131752080, null);
                i2.P = true;
            }
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            ArrayList arrayList3 = new ArrayList();
            m00.s(null, 2131752070, arrayList, 2131232094, arrayList2);
            arrayList3.add(0);
            if (this.R) {
                m00.s(null, 2131752077, arrayList, 2131232426, arrayList2);
                arrayList3.add(4);
            }
            m00.s(null, 2131752085, arrayList, 2131232300, arrayList2);
            arrayList3.add(1);
            if (this.K) {
                m00.s(null, 2131752083, arrayList, 2131232362, arrayList2);
                arrayList3.add(2);
            }
            if (z) {
                m00.s(null, 2131751471, arrayList, 2131232116, arrayList2);
                arrayList3.add(3);
            }
            int[] iArr = new int[arrayList2.size()];
            int size = arrayList2.size();
            for (int i3 = 0; i3 < size; i3++) {
                iArr[i3] = ((Integer) arrayList2.get(i3)).intValue();
            }
            tq5 tq5Var = new tq5(this, arrayList3, runnable, (byte) 0);
            i2.L = (CharSequence[]) arrayList.toArray(new CharSequence[0]);
            i2.M = iArr;
            i2.K = tq5Var;
            i2.G0 = onDismissListener;
            this.a.showDialog(i2);
            if (z) {
                int i4 = zsb.q7;
                int w0 = zsb.w0(null, i4, false);
                int i5 = zsb.p7;
                i2.s0(arrayList.size() - 1, w0, zsb.w0(null, i5, false));
                int size2 = arrayList.size() - 1;
                if (size2 >= 0 && size2 < i2.v0.size() && (sx0Var = (sx0) i2.v0.get(size2)) != null && sx0Var.getTextView() != null && sx0Var.getImageView() != null) {
                    xtb.X(sx0Var.getTextView(), i4, null);
                    xtb.s(sx0Var.getImageView(), i5, null, PorterDuff.Mode.MULTIPLY);
                }
            }
        }
    }

    public final void o(String str, String str2, Pair pair, boolean z) {
        ArrayList arrayList = new ArrayList();
        rr6 rr6Var = new rr6(0, str, ((Integer) pair.first).intValue(), false, 0, 0);
        rr6Var.m(pair);
        rr6Var.b = z;
        rr6Var.c = str2;
        arrayList.add(rr6Var);
        PhotoViewer.r0().T1(null, this.a, null);
        PhotoViewer.r0().o1(arrayList, 0, 1, false, new vq5(this, arrayList), null);
        PhotoViewer.r0().Q = true;
    }

    public final void p(String str, String str2, boolean z) {
        o(str, str2, new Pair(0, 0), z);
    }

    public final void q() {
        if (this.a == null) {
            return;
        }
        HashMap hashMap = new HashMap();
        ArrayList arrayList = new ArrayList();
        qd8 qd8Var = new qd8(0, null, hashMap, arrayList, 1, false, null, this.S);
        ?? obj = new Object();
        obj.d = this;
        obj.b = hashMap;
        obj.c = arrayList;
        qd8Var.t0 = obj;
        qd8Var.j0(1, false);
        qd8Var.q0 = this.b.getInitialSearchString();
        boolean z = this.T;
        e eVar = this.a;
        if (z) {
            eVar.showAsSheet(qd8Var);
        } else {
            eVar.presentFragment(qd8Var);
        }
    }

    public final void r(boolean z, Bitmap bitmap, z77 z77Var) {
        TLRPC.VideoSize videoSize;
        if (bitmap != null) {
            this.O = null;
            this.N = null;
            this.E = null;
            this.y = null;
            if (z77Var == null) {
                videoSize = null;
            } else {
                videoSize = z77Var.s;
            }
            this.P = videoSize;
            this.h = hq5.T(bitmap, 800.0f, 800.0f, 80, 320, 320);
            TLRPC.PhotoSize T = hq5.T(bitmap, 150.0f, 150.0f, 80, 150, 150);
            this.n = T;
            if (T != null) {
                try {
                    ud4.H(this.d);
                    Bitmap decodeFile = BitmapFactory.decodeFile(ud4.L(this.n, null, true, true).getAbsolutePath());
                    this.r = decodeFile;
                    hq5.z().K(new BitmapDrawable(decodeFile), this.n.location.volume_id + "_" + this.n.location.local_id + "@50_50", true);
                } catch (Throwable unused) {
                }
            }
            bitmap.recycle();
            if (this.h != null) {
                yfc.h(this.d).u(false);
                StringBuilder sb = new StringBuilder();
                sb.append(ud4.A(4));
                sb.append("/");
                sb.append(this.h.location.volume_id);
                sb.append("_");
                this.w = jm9.k(sb, this.h.location.local_id, ".jpg");
                if (this.L) {
                    if (z77Var != null && z77Var.r0 != null) {
                        if (this.J && !fg7.s1(this.d).l4.M0.f) {
                            xq5 xq5Var = this.b;
                            if (xq5Var != null) {
                                xq5Var.O(z, true);
                            }
                            xq5 xq5Var2 = this.b;
                            if (xq5Var2 != null) {
                                xq5Var2.U(null, null, 0.0d, null, this.h, this.n, this.s, null);
                                this.b.U(null, null, this.Q, this.y, this.h, this.n, this.s, this.P);
                                b();
                                return;
                            }
                            return;
                        }
                        this.E = z77Var;
                        pjc pjcVar = z77Var.r0;
                        long j = pjcVar.a;
                        if (j < 0) {
                            j = 0;
                        }
                        this.Q = (pjcVar.c - j) / 1000000.0d;
                        pjcVar.Y = false;
                        kr7.f(this.d).a(this, kr7.a2);
                        kr7.f(this.d).a(this, kr7.c2);
                        kr7.f(this.d).a(this, kr7.b2);
                        MediaController.z().j0(z77Var, true, true, false);
                        this.w = null;
                        xq5 xq5Var3 = this.b;
                        if (xq5Var3 != null) {
                            xq5Var3.O(z, true);
                        }
                        this.s = true;
                    } else {
                        xq5 xq5Var4 = this.b;
                        if (xq5Var4 != null) {
                            xq5Var4.O(z, false);
                        }
                        this.s = false;
                    }
                    kr7.f(this.d).a(this, kr7.U1);
                    kr7.f(this.d).a(this, kr7.W1);
                    kr7.f(this.d).a(this, kr7.V1);
                    if (this.w != null) {
                        ud4.H(this.d).j0(false, 16777216, this.w, true);
                    }
                }
                xq5 xq5Var5 = this.b;
                if (xq5Var5 != null) {
                    xq5Var5.U(null, null, 0.0d, null, this.h, this.n, this.s, null);
                }
            }
        }
    }

    public final void s(rr6 rr6Var) {
        Bitmap G;
        String str = rr6Var.h;
        if (str == null) {
            str = rr6Var.I;
        }
        z77 z77Var = null;
        if ((rr6Var.b || rr6Var.s != null) && !rr6Var.d()) {
            TLRPC.TL_message tL_message = new TLRPC.TL_message();
            tL_message.id = 0;
            tL_message.message = "";
            tL_message.media = new TLRPC.TL_messageMediaEmpty();
            tL_message.action = new TLRPC.TL_messageActionEmpty();
            tL_message.dialog_id = 0L;
            z77 z77Var2 = new z77(yfc.t0, tL_message, false, false);
            TLRPC.Message message = z77Var2.k;
            File A = ud4.A(4);
            message.attachPath = new File(A, sja.p() + "_avatar.mp4").getAbsolutePath();
            z77Var2.r0 = rr6Var.s;
            z77Var2.s = rr6Var.S;
            G = hq5.G(rr6Var.c, null, 800.0f, 800.0f, true);
            z77Var = z77Var2;
        } else {
            G = hq5.G(str, null, 800.0f, 800.0f, true);
        }
        r(false, G, z77Var);
    }
}
