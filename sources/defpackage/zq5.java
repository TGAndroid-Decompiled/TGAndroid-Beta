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
public final class zq5 implements jr7 {
    public a87 E;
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
    public yq5 b;
    public j22 c;
    public String f;
    public TLRPC.PhotoSize h;
    public TLRPC.PhotoSize n;
    public Bitmap r;
    public boolean s;
    public String w;
    public String x;
    public String y;
    public final int d = bgc.t0;
    public boolean H = true;
    public boolean K = true;
    public boolean L = true;
    public final ImageReceiver e = new ImageReceiver(null);

    public zq5(int i, boolean z, boolean z2) {
        this.R = z;
        this.J = z2;
        this.W = i;
    }

    public final void a() {
        this.U = true;
        String str = this.w;
        int i = this.d;
        if (str != null) {
            vd4.H(i).b(this.w, false);
        }
        if (this.x != null) {
            vd4.H(i).b(this.x, false);
        }
        yq5 yq5Var = this.b;
        if (yq5Var != null) {
            yq5Var.T();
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
                yq5 yq5Var = this.b;
                if (yq5Var != null && yq5Var.x()) {
                    yq5 yq5Var2 = this.b;
                    Objects.requireNonNull(yq5Var2);
                    ig0Var = new ig0(yq5Var2, (byte) 3);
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
                    qx0Var.setText(ve6.M0(2131752078, null));
                } else {
                    qx0Var.setText(ve6.M0(2131752080, null));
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
                j22Var.d3 = new vq5(this);
                j22Var.V0 = this;
            }
            qx0 qx0Var2 = j22Var.v2;
            byte b3 = this.V;
            if (b3 == 1) {
                qx0Var2.setText(ve6.a0("SetPhotoFor", null, 2131745238, this.M.first_name));
            } else if (b3 == 2) {
                qx0Var2.setText(ve6.a0("SuggestPhotoFor", null, 2131744051, this.M.first_name));
            }
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        yq5 yq5Var;
        e eVar;
        String str;
        int i3 = nr7.W1;
        int i4 = nr7.V1;
        int i5 = this.d;
        int i6 = nr7.U1;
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
                    yq5 yq5Var2 = this.b;
                    this.X = min;
                    yq5Var2.H(min);
                    return;
                }
                return;
            }
            int i7 = nr7.S1;
            int i8 = nr7.R1;
            int i9 = nr7.Z1;
            int i10 = nr7.Y1;
            if (i != i10 && i != i9 && i != i8 && i != i7) {
                int i11 = nr7.c2;
                int i12 = nr7.b2;
                int i13 = nr7.a2;
                if (i == i11) {
                    if (((a87) objArr[0]) == this.E && this.a != null) {
                        nr7.f(i5).n(this, i13);
                        nr7.f(i5).n(this, i11);
                        nr7.f(i5).n(this, i12);
                        b();
                        return;
                    }
                    return;
                } else if (i == i12) {
                    if (((a87) objArr[0]) == this.E && this.a != null) {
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
                            Bitmap r = nca.r(str3, (long) (longValue3 * 1000.0d), null, true);
                            if (r != null) {
                                vd4.H(i5);
                                File L = vd4.L(this.n, null, true, true);
                                if (L != null) {
                                    if (r11.a) {
                                        ae4.d("delete file " + L);
                                    }
                                    L.delete();
                                }
                                vd4.H(i5);
                                File L2 = vd4.L(this.h, null, true, true);
                                if (L2 != null) {
                                    if (r11.a) {
                                        ae4.d("delete file " + L2);
                                    }
                                    L2.delete();
                                }
                                this.h = iq5.T(r, 800.0f, 800.0f, 80, 320, 320);
                                TLRPC.PhotoSize T = iq5.T(r, 150.0f, 150.0f, 80, 150, 150);
                                this.n = T;
                                if (T != null) {
                                    try {
                                        vd4.H(i5);
                                        Bitmap decodeFile = BitmapFactory.decodeFile(vd4.L(this.n, null, true, true).getAbsolutePath());
                                        iq5.z().K(new BitmapDrawable(decodeFile), this.n.location.volume_id + "_" + this.n.location.local_id + "@50_50", true);
                                    } catch (Throwable unused) {
                                    }
                                }
                            }
                            nr7.f(i5).n(this, i13);
                            nr7.f(i5).n(this, i11);
                            nr7.f(i5).n(this, i12);
                            this.y = str3;
                            this.x = str3;
                            this.E = null;
                            return;
                        }
                        return;
                    }
                    return;
                } else if (i == i13 && ((a87) objArr[0]) == this.E && (eVar = this.a) != null) {
                    this.x = (String) objArr[1];
                    eVar.getFileLoader().i0(this.x, false, false, (int) this.E.r0.q, 33554432, false);
                    return;
                } else {
                    return;
                }
            }
            this.X = 1.0f;
            if (((String) objArr[0]).equals(this.w)) {
                nr7.f(i5).n(this, i10);
                nr7.f(i5).n(this, i9);
                nr7.f(i5).n(this, i8);
                nr7.f(i5).n(this, i7);
                this.w = null;
                if (i != i10 && i != i8) {
                    this.e.g0(null);
                    yq5 yq5Var3 = this.b;
                    if (yq5Var3 != null) {
                        yq5Var3.T();
                        return;
                    }
                    return;
                }
                r(false, iq5.G(this.F, null, 800.0f, 800.0f, true), null);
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
            nr7.f(i5).n(this, i6);
            nr7.f(i5).n(this, i3);
            nr7.f(i5).n(this, i4);
            if (i == i6 && (yq5Var = this.b) != null) {
                yq5Var.U(this.N, this.O, this.Q, this.y, this.h, this.n, this.s, this.P);
            }
            b();
        }
    }

    public final void e(ArrayList arrayList, boolean z) {
        a87 a87Var;
        boolean z2;
        Bitmap G;
        if (!arrayList.isEmpty()) {
            mca mcaVar = (mca) arrayList.get(0);
            Bitmap bitmap = null;
            if ((mcaVar.o || mcaVar.k != null) && !mcaVar.p) {
                TLRPC.TL_message tL_message = new TLRPC.TL_message();
                tL_message.id = 0;
                tL_message.message = "";
                tL_message.media = new TLRPC.TL_messageMediaEmpty();
                tL_message.action = new TLRPC.TL_messageActionEmpty();
                tL_message.dialog_id = 0L;
                a87Var = new a87(bgc.t0, tL_message, false, false);
                a87Var.k.attachPath = new File(vd4.A(4), vja.p() + "_avatar.mp4").getAbsolutePath();
                a87Var.r0 = mcaVar.k;
                a87Var.s = mcaVar.v;
                bitmap = iq5.G(mcaVar.e, null, 800.0f, 800.0f, true);
            } else {
                String str = mcaVar.c;
                if (str != null) {
                    G = iq5.G(str, null, 800.0f, 800.0f, true);
                } else {
                    wr6 wr6Var = mcaVar.l;
                    if (wr6Var != null) {
                        TLRPC.Photo photo = wr6Var.K;
                        ImageReceiver imageReceiver = this.e;
                        int i = this.d;
                        if (photo != null) {
                            TLRPC.PhotoSize x = vd4.x(photo.sizes, gl.Z0(false), false, null, false);
                            if (x != null) {
                                vd4.H(i);
                                File L = vd4.L(x, null, true, true);
                                this.F = L.getAbsolutePath();
                                if (!L.exists()) {
                                    vd4.H(i);
                                    L = vd4.L(x, null, false, true);
                                    if (!L.exists()) {
                                        L = null;
                                    }
                                }
                                if (L != null) {
                                    G = iq5.G(L.getAbsolutePath(), null, 800.0f, 800.0f, true);
                                } else {
                                    nr7.f(i).a(this, nr7.Y1);
                                    nr7.f(i).a(this, nr7.Z1);
                                    this.w = vd4.s(null, x.location);
                                    imageReceiver.d0(jq5.i(x, mcaVar.l.K), null, null, "jpg", null, 1);
                                }
                            }
                            G = null;
                        } else if (wr6Var.C != null) {
                            File file = new File(vd4.A(4), Utilities.a(mcaVar.l.C) + "." + iq5.x(mcaVar.l.C, "jpg"));
                            this.F = file.getAbsolutePath();
                            if (file.exists() && file.length() != 0) {
                                G = iq5.G(file.getAbsolutePath(), null, 800.0f, 800.0f, true);
                            } else {
                                this.w = mcaVar.l.C;
                                nr7.f(i).a(this, nr7.R1);
                                nr7.f(i).a(this, nr7.S1);
                                imageReceiver.e0(mcaVar.l.C, null, null, "jpg", 1L);
                            }
                        }
                    }
                    z2 = z;
                    a87Var = null;
                    r(z2, bitmap, a87Var);
                }
                a87Var = null;
                bitmap = G;
            }
            z2 = z;
            r(z2, bitmap, a87Var);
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
                        gl.d3(new uj5(this, intent.getData(), (byte) 9));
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
                ae4.g(e, true);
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
        fc8 fc8Var = new fc8(i, false, false, null);
        fc8Var.F = this.K;
        fc8Var.Y = new tq3(this);
        this.a.presentFragment(fc8Var);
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
                        j22Var2.R0 = new xq5(b, this.M);
                    }
                    this.a.showDialog(j22Var2);
                    return;
                }
                return;
            }
            yx0 i2 = yo8.i(eVar2.getParentActivity(), false, 1, null);
            if (i == 1) {
                i2.O = ve6.a0("SetPhotoFor", null, 2131745238, this.M.first_name);
                i2.P = true;
            } else if (i == 2) {
                i2.O = ve6.a0("SuggestPhotoFor", null, 2131744051, this.M.first_name);
                i2.P = true;
            } else {
                i2.O = ve6.M0(2131752080, null);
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
            uq5 uq5Var = new uq5(this, arrayList3, runnable, (byte) 0);
            i2.L = (CharSequence[]) arrayList.toArray(new CharSequence[0]);
            i2.M = iArr;
            i2.K = uq5Var;
            i2.G0 = onDismissListener;
            this.a.showDialog(i2);
            if (z) {
                int i4 = ctb.q7;
                int w0 = ctb.w0(null, i4, false);
                int i5 = ctb.p7;
                i2.s0(arrayList.size() - 1, w0, ctb.w0(null, i5, false));
                int size2 = arrayList.size() - 1;
                if (size2 >= 0 && size2 < i2.v0.size() && (sx0Var = (sx0) i2.v0.get(size2)) != null && sx0Var.getTextView() != null && sx0Var.getImageView() != null) {
                    aub.X(sx0Var.getTextView(), i4, null);
                    aub.s(sx0Var.getImageView(), i5, null, PorterDuff.Mode.MULTIPLY);
                }
            }
        }
    }

    public final void o(String str, String str2, Pair pair, boolean z) {
        ArrayList arrayList = new ArrayList();
        sr6 sr6Var = new sr6(0, str, ((Integer) pair.first).intValue(), false, 0, 0);
        sr6Var.m(pair);
        sr6Var.b = z;
        sr6Var.c = str2;
        arrayList.add(sr6Var);
        PhotoViewer.r0().T1(null, this.a, null);
        PhotoViewer.r0().o1(arrayList, 0, 1, false, new wq5(this, arrayList), null);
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
        td8 td8Var = new td8(0, null, hashMap, arrayList, 1, false, null, this.S);
        ?? obj = new Object();
        obj.d = this;
        obj.b = hashMap;
        obj.c = arrayList;
        td8Var.t0 = obj;
        td8Var.j0(1, false);
        td8Var.q0 = this.b.getInitialSearchString();
        boolean z = this.T;
        e eVar = this.a;
        if (z) {
            eVar.showAsSheet(td8Var);
        } else {
            eVar.presentFragment(td8Var);
        }
    }

    public final void r(boolean z, Bitmap bitmap, a87 a87Var) {
        TLRPC.VideoSize videoSize;
        if (bitmap != null) {
            this.O = null;
            this.N = null;
            this.E = null;
            this.y = null;
            if (a87Var == null) {
                videoSize = null;
            } else {
                videoSize = a87Var.s;
            }
            this.P = videoSize;
            this.h = iq5.T(bitmap, 800.0f, 800.0f, 80, 320, 320);
            TLRPC.PhotoSize T = iq5.T(bitmap, 150.0f, 150.0f, 80, 150, 150);
            this.n = T;
            if (T != null) {
                try {
                    vd4.H(this.d);
                    Bitmap decodeFile = BitmapFactory.decodeFile(vd4.L(this.n, null, true, true).getAbsolutePath());
                    this.r = decodeFile;
                    iq5.z().K(new BitmapDrawable(decodeFile), this.n.location.volume_id + "_" + this.n.location.local_id + "@50_50", true);
                } catch (Throwable unused) {
                }
            }
            bitmap.recycle();
            if (this.h != null) {
                bgc.h(this.d).u(false);
                StringBuilder sb = new StringBuilder();
                sb.append(vd4.A(4));
                sb.append("/");
                sb.append(this.h.location.volume_id);
                sb.append("_");
                this.w = mm9.k(sb, this.h.location.local_id, ".jpg");
                if (this.L) {
                    if (a87Var != null && a87Var.r0 != null) {
                        if (this.J && !fg7.s1(this.d).l4.M0.f) {
                            yq5 yq5Var = this.b;
                            if (yq5Var != null) {
                                yq5Var.O(z, true);
                            }
                            yq5 yq5Var2 = this.b;
                            if (yq5Var2 != null) {
                                yq5Var2.U(null, null, 0.0d, null, this.h, this.n, this.s, null);
                                this.b.U(null, null, this.Q, this.y, this.h, this.n, this.s, this.P);
                                b();
                                return;
                            }
                            return;
                        }
                        this.E = a87Var;
                        sjc sjcVar = a87Var.r0;
                        long j = sjcVar.a;
                        if (j < 0) {
                            j = 0;
                        }
                        this.Q = (sjcVar.c - j) / 1000000.0d;
                        sjcVar.Y = false;
                        nr7.f(this.d).a(this, nr7.a2);
                        nr7.f(this.d).a(this, nr7.c2);
                        nr7.f(this.d).a(this, nr7.b2);
                        MediaController.z().j0(a87Var, true, true, false);
                        this.w = null;
                        yq5 yq5Var3 = this.b;
                        if (yq5Var3 != null) {
                            yq5Var3.O(z, true);
                        }
                        this.s = true;
                    } else {
                        yq5 yq5Var4 = this.b;
                        if (yq5Var4 != null) {
                            yq5Var4.O(z, false);
                        }
                        this.s = false;
                    }
                    nr7.f(this.d).a(this, nr7.U1);
                    nr7.f(this.d).a(this, nr7.W1);
                    nr7.f(this.d).a(this, nr7.V1);
                    if (this.w != null) {
                        vd4.H(this.d).j0(false, 16777216, this.w, true);
                    }
                }
                yq5 yq5Var5 = this.b;
                if (yq5Var5 != null) {
                    yq5Var5.U(null, null, 0.0d, null, this.h, this.n, this.s, null);
                }
            }
        }
    }

    public final void s(sr6 sr6Var) {
        Bitmap G;
        String str = sr6Var.h;
        if (str == null) {
            str = sr6Var.I;
        }
        a87 a87Var = null;
        if ((sr6Var.b || sr6Var.s != null) && !sr6Var.d()) {
            TLRPC.TL_message tL_message = new TLRPC.TL_message();
            tL_message.id = 0;
            tL_message.message = "";
            tL_message.media = new TLRPC.TL_messageMediaEmpty();
            tL_message.action = new TLRPC.TL_messageActionEmpty();
            tL_message.dialog_id = 0L;
            a87 a87Var2 = new a87(bgc.t0, tL_message, false, false);
            TLRPC.Message message = a87Var2.k;
            File A = vd4.A(4);
            message.attachPath = new File(A, vja.p() + "_avatar.mp4").getAbsolutePath();
            a87Var2.r0 = sr6Var.s;
            a87Var2.s = sr6Var.S;
            G = iq5.G(sr6Var.c, null, 800.0f, 800.0f, true);
            a87Var = a87Var2;
        } else {
            G = iq5.G(str, null, 800.0f, 800.0f, true);
        }
        r(false, G, a87Var);
    }
}
