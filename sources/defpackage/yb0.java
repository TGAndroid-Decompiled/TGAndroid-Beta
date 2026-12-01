package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.text.SpannableStringBuilder;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
public final class yb0 extends e {
    public static final int[][] d0 = {new int[]{-11302949, -11562789, -10430789, -11480359}, new int[]{-11229725, -12014137, -10234219, -10819908}, new int[]{-12927610, -11158198, -3355566, -5191850}, new int[]{-8164117, -5281560, -2200166, -2525971}, new int[]{-1287263, -1350281, -1337532, -885148}, new int[]{-1419145, -1936819, -742839, -1014448}, new int[]{-1017772, -1212871, -998847, -1003446}};
    public static final int[][] e0 = {new int[]{-7035984, -9667705}, new int[]{-1334949, -6199504}, new int[]{-1525432, -4686800}, new int[]{-11117215, -12893369}, new int[]{-15000805, -16777216}, new int[]{-10588271, -12496267}, new int[]{-5344541, -7842635}, new int[]{-5278276, -7777898}, new int[]{-4036162, -7650428}, new int[]{-2459992, -5351279}, new int[]{-1678221, -5814951}, new int[]{-9659148, -10720532}, new int[]{-12149549, -13731672}, new int[]{-12350279, -13802877}, new int[]{-10046854, -13404051}, new int[]{-8276302, -11822442}, new int[]{-10760507, -13200754}, new int[]{-10496401, -13525130}, new int[]{-1668548, -2862189}, new int[]{-9706766, -10062345}, new int[]{-3838476, -10456076}, new int[]{-1324753, -11225016}, new int[]{-10046854, -13404051}, new int[]{-3492512, -7569348}, new int[]{-5394320, -9732780}, new int[]{-7039865, -9408414}, new int[]{-5202023, -7373198}, new int[]{-3701922, -6397115}, new int[]{-4427695, -6859449}, new int[]{-7379371, -9944001}};
    public FrameLayout E;
    public float F;
    public boolean G;
    public ValueAnimator H;
    public a I;
    public t01 J;
    public ub0 K;
    public nb1 L;
    public boolean M;
    public ValueAnimator N;
    public float O;
    public final Paint P;
    public int Q;
    public boolean R;
    public r7 S;
    public kb0 T;
    public final wq5 U;
    public boolean V;
    public TextView W;
    public TextView X;
    public final yq5 Y;
    public tb0 Z;
    public pb0 a;
    public boolean a0;
    public rb0 b;
    public float b0;
    public int c;
    public ValueAnimator c0;
    public int d;
    public View e;
    public boolean f;
    public boolean h;
    public boolean n;
    public stb r;
    public CharSequence s;
    public SpannableStringBuilder w;
    public boolean x;
    public o51 y;

    public yb0(yq5 yq5Var, wq5 wq5Var) {
        super(null);
        this.P = new Paint();
        this.R = true;
        this.a0 = false;
        this.b0 = 0.0f;
        this.Y = yq5Var;
        this.U = wq5Var;
    }

    @Override
    public final View createView(Context context) {
        String M0;
        this.hasOwnBackground = true;
        this.actionBar.setBackgroundDrawable(null);
        this.actionBar.setCastShadows(false);
        this.actionBar.setAddToContainer(false);
        this.actionBar.setOccupyStatusBar(true);
        a aVar = this.actionBar;
        int i = etb.G6;
        cub.l(aVar, 5, i, null);
        cub.l(this.actionBar, 1, i, null);
        cub.l(this.actionBar, 3, etb.i6, null);
        this.actionBar.setBackButtonDrawable(new qd0(false));
        this.actionBar.setAllowOverlayTitle(false);
        this.actionBar.setTitle(ue6.M0(2131746997, null));
        this.actionBar.setActionBarMenuOnItemClick(new nb0(this, (byte) 0));
        this.actionBar.getTitleTextView().setAlpha(0.0f);
        a aVar2 = new a(getParentActivity(), null);
        this.I = aVar2;
        aVar2.setCastShadows(false);
        this.I.setAddToContainer(false);
        this.I.setOccupyStatusBar(true);
        this.I.setClipChildren(false);
        int o = yn2.o(-1, 60);
        this.I.L(-1, false);
        this.I.setBackButtonDrawable(new qd0(false));
        this.I.setAllowOverlayTitle(false);
        this.I.K(o, false);
        r6 x = this.I.x();
        x.setClipChildren(false);
        wq5 wq5Var = this.U;
        if (wq5Var != null && wq5Var.c == 2) {
            M0 = ue6.M0(2131744051, null);
        } else {
            M0 = ue6.M0(2131745237, null);
        }
        r7 e = x.e(1, M0);
        this.S = e;
        e.setBackground(etb.f0(o, 3, -1));
        this.I.setActionBarMenuOnItemClick(new nb0(this, (byte) 1));
        this.r = new stb((byte) 2, getParentActivity(), this);
        ob0 ob0Var = new ob0(this, context);
        ob0Var.setFitsSystemWindows(true);
        cub.h(etb.a7, null, ob0Var);
        this.r.setClipChildren(false);
        this.r.setClipToPadding(false);
        this.r.setPadding(0, gl.m, 0, 0);
        this.r.setOrientation(1);
        stb stbVar = this.r;
        pb0 pb0Var = new pb0(this, getParentActivity(), ob0Var);
        this.a = pb0Var;
        stbVar.addView(pb0Var);
        TextView textView = new TextView(getParentActivity());
        this.X = textView;
        textView.setText(ue6.M0(2131752096, null));
        TextView textView2 = this.X;
        int i2 = etb.y6;
        cub.X(textView2, i2, null);
        this.X.setTextSize(1, 14.0f);
        this.X.setGravity(17);
        this.r.addView(this.X, vxe.t(-1, -2, 0, 21, 10, 21, 10));
        qb0 qb0Var = new qb0(this, getParentActivity());
        ub0 ub0Var = new ub0(this, getParentActivity());
        this.K = ub0Var;
        qb0Var.addView(ub0Var);
        this.r.addView(qb0Var, vxe.t(-1, 48, 0, 12, 0, 12, 0));
        TextView textView3 = new TextView(getParentActivity());
        this.W = textView3;
        textView3.setText(ue6.M0(2131752088, null));
        cub.X(this.W, i2, null);
        this.W.setTextSize(1, 14.0f);
        this.W.setGravity(17);
        this.r.addView(this.W, vxe.t(-1, -2, 0, 21, 18, 21, 10));
        rb0 rb0Var = new rb0(this, this, getParentActivity(), getThemedColor(i));
        this.b = rb0Var;
        rb0Var.S = true;
        rb0Var.setAnimationsEnabled(this.fragmentBeginToShow);
        this.b.setClipChildren(false);
        this.r.addView(this.b, vxe.t(-1, -1, 0, 12, 0, 12, 12));
        this.r.setClipChildren(false);
        ob0Var.addView(this.r, vxe.d(-1, -1.0f, 0, 0.0f, 0.0f, 0.0f, 64.0f));
        View view = new View(getParentActivity());
        this.e = view;
        view.setVisibility(8);
        o51 o51Var = new o51(this.resourceProvider, context, true);
        this.y = o51Var;
        o51Var.f();
        this.y.d.r(false, false);
        byte b = this.Y.W;
        if (b == 1) {
            this.s = ue6.M0(2131745257, null);
        } else if (b == 3) {
            this.s = ue6.M0(2131745254, null);
        } else if (b == 2) {
            this.s = ue6.M0(2131745243, null);
        } else if (wq5Var != null && wq5Var.c == 2) {
            this.s = ue6.M0(2131744051, null);
        } else {
            this.s = ue6.M0(2131745241, null);
        }
        this.s = new SpannableStringBuilder(this.s);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(this.s);
        spannableStringBuilder.append((CharSequence) " l");
        spannableStringBuilder.setSpan(new zn2(2131232250, 0), spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
        this.w = spannableStringBuilder;
        this.x = false;
        this.y.i(this.s, false, true);
        this.y.setOnClickListener(new k1(this, (byte) 14));
        this.E = new FrameLayout(context);
        ob0Var.addView(this.y, vxe.d(-1, 48.0f, 80, 16.0f, 16.0f, 16.0f, 16.0f));
        ob0Var.addView(this.E, vxe.d(-1, 80.0f, 80, 8.0f, 16.0f, 8.0f, 64.0f));
        ob0Var.addView(this.actionBar);
        ob0Var.addView(this.I);
        ob0Var.addView(this.e, vxe.c(-1.0f, -1));
        nb1 nb1Var = new nb1(ob0Var);
        this.L = nb1Var;
        nb1Var.h = new ib0(this, (byte) 0);
        this.fragmentView = ob0Var;
        return ob0Var;
    }

    public final void h0() {
        ValueAnimator valueAnimator = this.H;
        if (valueAnimator != null) {
            valueAnimator.removeAllListeners();
            this.H.cancel();
            this.H = null;
        }
    }

    public final void i0() {
        if (getParentActivity() == null) {
            return;
        }
        if (this.n) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
            String M0 = ue6.M0(2131746995, null);
            hd hdVar = alertDialog$Builder.a;
            hdVar.U = M0;
            hdVar.S = ue6.M0(2131751362, null);
            alertDialog$Builder.j(ue6.M0(2131747297, null), new jb0(this, (byte) 1));
            alertDialog$Builder.g(ue6.M0(2131752562, null), null);
            showDialog(hdVar);
            hdVar.h();
            return;
        }
        finishFragment();
    }

    @Override
    public final boolean isLightStatusBar() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yb0.isLightStatusBar():boolean");
    }

    @Override
    public final boolean isSwipeBackEnabled(MotionEvent motionEvent) {
        return false;
    }

    public final boolean j0() {
        if (dgc.h(this.currentAccount).p()) {
            return false;
        }
        pb0 pb0Var = this.a;
        tb0 tb0Var = pb0Var.h;
        if ((tb0Var == null || !tb0Var.b) && !pb0Var.n) {
            return false;
        }
        return true;
    }

    public final void k0() {
        int i;
        File file;
        rr6 rr6Var;
        if (this.a.getImageReceiver() != null && this.a.getImageReceiver().C()) {
            if (j0()) {
                new p31(this.E, this.resourceProvider).Q(2131624213, 36, gl.O2(ue6.M0(2131746784, null), -1, 2, new ib0(this, (byte) 1), null)).j();
                return;
            }
            t01 t01Var = this.J;
            if (t01Var != null) {
                pb0 pb0Var = this.a;
                tb0 tb0Var = pb0Var.h;
                long j = pb0Var.a;
                TLRPC.Document document = pb0Var.b;
                yb0 yb0Var = (yb0) t01Var.c;
                boolean z = ChatAttachAlertPhotoLayout.J1;
                j22 j22Var = ((ChatAttachAlertPhotoLayout) t01Var.b).d;
                HashMap hashMap = ChatAttachAlertPhotoLayout.L1;
                hashMap.clear();
                Bitmap createBitmap = Bitmap.createBitmap(800, 800, Bitmap.Config.ARGB_8888);
                Canvas canvas = new Canvas(createBitmap);
                d45 d45Var = new d45();
                if (tb0Var != null) {
                    i = 0;
                    d45Var.d(tb0Var.c, tb0Var.d, tb0Var.e, tb0Var.f);
                } else {
                    i = 0;
                    int[] iArr = d0[0];
                    d45Var.d(iArr[0], iArr[1], iArr[2], iArr[3]);
                }
                d45Var.b(0.0f, 0.0f, 800.0f, 800.0f);
                canvas.drawRect(0.0f, 0.0f, 800.0f, 800.0f, d45Var.c);
                File A = ud4.A(4);
                StringBuilder sb = new StringBuilder();
                byte b = 4;
                sb.append(wja.p());
                sb.append("avatar_background.png");
                File file2 = new File(A, sb.toString());
                try {
                    file2.createNewFile();
                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                    createBitmap.compress(Bitmap.CompressFormat.PNG, i, byteArrayOutputStream);
                    byte[] byteArray = byteArrayOutputStream.toByteArray();
                    FileOutputStream fileOutputStream = new FileOutputStream(file2);
                    fileOutputStream.write(byteArray);
                    fileOutputStream.flush();
                    fileOutputStream.close();
                } catch (IOException e) {
                    e.printStackTrace();
                }
                ImageReceiver imageReceiver = pb0Var.getImageReceiver();
                if (imageReceiver.m() != null) {
                    Bitmap p = imageReceiver.m().p();
                    ImageReceiver imageReceiver2 = new ImageReceiver(null);
                    imageReceiver2.f0(p);
                    imageReceiver2.i0(120.0f, 120.0f, 560.0f, 560.0f);
                    imageReceiver2.q0(72);
                    imageReceiver2.h(canvas, null);
                    imageReceiver2.f();
                    p.recycle();
                    file = file2;
                } else {
                    if (imageReceiver.y() != null) {
                        file = file2;
                        imageReceiver.y().I(0, false, true);
                    } else {
                        file = file2;
                    }
                    imageReceiver.i0(120.0f, 120.0f, 560.0f, 560.0f);
                    imageReceiver.q0(72);
                    imageReceiver.h(canvas, null);
                }
                File file3 = new File(ud4.A(4), wja.p() + "avatar_background.png");
                try {
                    file3.createNewFile();
                    ByteArrayOutputStream byteArrayOutputStream2 = new ByteArrayOutputStream();
                    createBitmap.compress(Bitmap.CompressFormat.PNG, 0, byteArrayOutputStream2);
                    byte[] byteArray2 = byteArrayOutputStream2.toByteArray();
                    FileOutputStream fileOutputStream2 = new FileOutputStream(file3);
                    fileOutputStream2.write(byteArray2);
                    fileOutputStream2.flush();
                    fileOutputStream2.close();
                } catch (IOException e2) {
                    e2.printStackTrace();
                }
                if (pb0Var.getImageReceiver().m() == null && pb0Var.getImageReceiver().y() == null) {
                    rr6Var = new rr6(0, file3.getPath(), 0, false, 0, 0);
                } else {
                    rr6Var = new rr6(0, file.getPath(), 0, false, 0, 0);
                    rr6Var.c = file3.getPath();
                    if (pb0Var.a != 0) {
                        TLRPC.TL_videoSizeEmojiMarkup tL_videoSizeEmojiMarkup = new TLRPC.TL_videoSizeEmojiMarkup();
                        tL_videoSizeEmojiMarkup.emoji_id = pb0Var.a;
                        tL_videoSizeEmojiMarkup.background_colors.add(Integer.valueOf(pb0Var.h.c));
                        int i2 = pb0Var.h.d;
                        if (i2 != 0) {
                            tL_videoSizeEmojiMarkup.background_colors.add(Integer.valueOf(i2));
                        }
                        int i3 = pb0Var.h.e;
                        if (i3 != 0) {
                            tL_videoSizeEmojiMarkup.background_colors.add(Integer.valueOf(i3));
                        }
                        int i4 = pb0Var.h.f;
                        if (i4 != 0) {
                            tL_videoSizeEmojiMarkup.background_colors.add(Integer.valueOf(i4));
                        }
                        rr6Var.S = tL_videoSizeEmojiMarkup;
                    } else if (pb0Var.b != null) {
                        TLRPC.TL_videoSizeStickerMarkup tL_videoSizeStickerMarkup = new TLRPC.TL_videoSizeStickerMarkup();
                        TLRPC.Document document2 = pb0Var.b;
                        tL_videoSizeStickerMarkup.sticker_id = document2.id;
                        tL_videoSizeStickerMarkup.stickerset = z77.i1(document2);
                        tL_videoSizeStickerMarkup.background_colors.add(Integer.valueOf(pb0Var.h.c));
                        int i5 = pb0Var.h.d;
                        if (i5 != 0) {
                            tL_videoSizeStickerMarkup.background_colors.add(Integer.valueOf(i5));
                        }
                        int i6 = pb0Var.h.e;
                        if (i6 != 0) {
                            tL_videoSizeStickerMarkup.background_colors.add(Integer.valueOf(i6));
                        }
                        int i7 = pb0Var.h.f;
                        if (i7 != 0) {
                            tL_videoSizeStickerMarkup.background_colors.add(Integer.valueOf(i7));
                        }
                        rr6Var.S = tL_videoSizeStickerMarkup;
                    }
                    vjc vjcVar = new vjc();
                    rr6Var.s = vjcVar;
                    vjcVar.o = file.getPath();
                    vjc vjcVar2 = rr6Var.s;
                    vjcVar2.k = 800;
                    vjcVar2.l = 800;
                    vjcVar2.h = 800;
                    vjcVar2.i = 800;
                    vjcVar2.I = true;
                    vjcVar2.m = -1;
                    vjcVar2.t = true;
                    vjcVar2.a = 0L;
                    vjcVar2.d = 0.0f;
                    vjcVar2.b = pb0Var.getDuration();
                    vjc vjcVar3 = rr6Var.s;
                    vjcVar3.n = 30;
                    vjcVar3.c = 0L;
                    long j2 = vjcVar3.b;
                    vjcVar3.q = (int) ((((float) j2) / 1000.0f) * 115200.0f);
                    vjcVar3.r = j2;
                    tjc tjcVar = new tjc();
                    tjcVar.a = (byte) 0;
                    if (document == null) {
                        document = vl.e(dgc.t0, j);
                    }
                    if (document != null) {
                        tjcVar.q = 560;
                        tjcVar.r = 560;
                        tjcVar.f = 0.7f;
                        tjcVar.g = 0.7f;
                        tjcVar.c = 0.15f;
                        tjcVar.d = 0.15f;
                        tjcVar.B = document;
                        tjcVar.C = null;
                        ud4.H(dgc.t0);
                        tjcVar.j = ud4.L(document, null, true, true).getAbsolutePath();
                        tjcVar.s = 0.13f;
                        if (z77.K2(document, true) || z77.N4(document)) {
                            boolean K2 = z77.K2(document, true);
                            byte b2 = tjcVar.b;
                            if (K2) {
                                b = 1;
                            }
                            tjcVar.b = (byte) (b2 | b);
                        }
                        if (z77.B4(document)) {
                            tjcVar.l = -1;
                            tjcVar.b = (byte) (tjcVar.b | 8);
                        }
                        rr6Var.s.G = new ArrayList();
                        rr6Var.s.G.add(tjcVar);
                    }
                }
                hashMap.put(-1, rr6Var);
                ChatAttachAlertPhotoLayout.M1.add(-1);
                j22Var.d3.z0(7, true, false, 0, 0, 0L, j22Var.w0(), false, 0L);
                if (!yb0Var.R) {
                    e eVar = j22Var.k1;
                    if (eVar != null) {
                        eVar.removeSelfFromStack();
                    }
                    yb0Var.finishFragment();
                }
            }
            if (this.R) {
                finishFragment();
            }
        }
    }

    public final void l0(boolean z, boolean z2, boolean z3) {
        float f;
        if (this.V) {
            return;
        }
        h0();
        float f2 = this.F;
        if (z) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        this.H = ValueAnimator.ofFloat(f2, f);
        if (z2) {
            this.a.x = this.F;
            or7.e().k(or7.u4, new Object[0]);
        }
        this.H.addUpdateListener(new n20((byte) 1, this, z2));
        this.H.addListener(new y5(this, z, z2, (byte) 2));
        ValueAnimator valueAnimator = this.H;
        if (z3) {
            valueAnimator.setInterpolator(q53.h);
            this.H.setDuration(350L);
            this.H.setStartDelay(150L);
        } else {
            valueAnimator.setInterpolator(q53.f);
            this.H.setDuration(250L);
        }
        this.H.start();
    }

    public final void m0(boolean z, long j, TLRPC.Document document) {
        pb0 pb0Var = this.a;
        pb0Var.a = j;
        pb0Var.b = document;
        int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        wb0 wb0Var = pb0Var.c;
        if (i == 0) {
            wb0Var.setAnimatedEmojiDrawable(null);
            this.a.c.getImageReceiver().Z(iq5.b(document), "100_100", null, null, rq3.f(document, etb.m6, 0.2f, null), 0L, "tgs", document, 0);
        } else {
            wb0Var.setAnimatedEmojiDrawable(new vl(14, this.currentAccount, j));
            this.a.c.getImageReceiver().f();
        }
        if (this.a.getImageReceiver() != null && this.a.getImageReceiver().m() != null) {
            this.a.getImageReceiver().m().y(0L, true, false);
        }
        if (this.a.getImageReceiver() != null && this.a.getImageReceiver().y() != null) {
            this.a.getImageReceiver().y().I(0, false, true);
        }
        this.n = true;
        s0();
    }

    public final void n0(boolean z, float f) {
        boolean z2;
        this.F = f;
        float f2 = ((this.d - this.c) - gl.m) * f;
        if (this.O == 0.0f) {
            this.r.setTranslationY(f2);
            this.y.setTranslationY(f2);
        }
        this.a.setTranslationY(((-(this.d - this.c)) / 2.0f) * f);
        this.fragmentView.invalidate();
        if (z) {
            pb0 pb0Var = this.a;
            if (f > 0.5f) {
                z2 = true;
            } else {
                z2 = false;
            }
            pb0Var.setExpanded(z2);
        }
    }

    public final void o0(float f) {
        if (this.b0 != f) {
            this.b0 = f;
            int f2 = yn2.f(f, -16777216, -1);
            int o = yn2.o(f2, 60);
            this.I.L(f2, false);
            this.S.setBackground(etb.f0(o, 3, -1));
        }
    }

    @Override
    public final boolean onBackPressed(boolean z) {
        if (this.n) {
            if (z) {
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                String M0 = ue6.M0(2131746995, null);
                hd hdVar = alertDialog$Builder.a;
                hdVar.U = M0;
                hdVar.S = ue6.M0(2131751362, null);
                alertDialog$Builder.j(ue6.M0(2131747297, null), new jb0(this, (byte) 0));
                alertDialog$Builder.g(ue6.M0(2131752562, null), null);
                showDialog(hdVar);
                hdVar.h();
            }
            return false;
        }
        return super.onBackPressed(z);
    }

    @Override
    public final void onResume() {
        super.onResume();
        gl.W2(getParentActivity(), getClassGuid());
    }

    public final void p0(long j) {
        pb0 pb0Var = this.a;
        if (pb0Var == 0) {
            return;
        }
        ?? obj = new Object();
        int[] iArr = d0[0];
        obj.c = iArr[0];
        obj.d = iArr[1];
        obj.e = iArr[2];
        obj.f = iArr[3];
        pb0Var.b(obj, false);
        s0();
        pb0 pb0Var2 = this.a;
        pb0Var2.a = j;
        pb0Var2.c.setAnimatedEmojiDrawable(new vl(14, this.currentAccount, j));
        this.K.F1(obj);
        this.b.setForUser(false);
    }

    public final void q0(ac0 ac0Var) {
        tb0 backgroundGradient = ac0Var.getBackgroundGradient();
        pb0 pb0Var = this.a;
        if (pb0Var == null) {
            return;
        }
        pb0Var.b(backgroundGradient, false);
        s0();
        if (ac0Var.getAnimatedEmoji() != null) {
            long h = ac0Var.getAnimatedEmoji().h();
            pb0 pb0Var2 = this.a;
            pb0Var2.a = h;
            pb0Var2.c.setAnimatedEmojiDrawable(new vl(14, this.currentAccount, h));
        }
        this.K.F1(backgroundGradient);
        this.b.setForUser(false);
    }

    public final void r0(TLRPC.VideoSize videoSize) {
        int i;
        int i2;
        int i3;
        ?? obj = new Object();
        obj.c = yn2.o(videoSize.background_colors.get(0).intValue(), 255);
        if (videoSize.background_colors.size() > 1) {
            i = yn2.o(videoSize.background_colors.get(1).intValue(), 255);
        } else {
            i = 0;
        }
        obj.d = i;
        if (videoSize.background_colors.size() > 2) {
            i2 = yn2.o(videoSize.background_colors.get(2).intValue(), 255);
        } else {
            i2 = 0;
        }
        obj.e = i2;
        if (videoSize.background_colors.size() > 3) {
            i3 = yn2.o(videoSize.background_colors.get(3).intValue(), 255);
        } else {
            i3 = 0;
        }
        obj.f = i3;
        this.a.b(obj, false);
        s0();
        TLRPC.Document document = null;
        if (videoSize instanceof TLRPC.TL_videoSizeEmojiMarkup) {
            m0(false, ((TLRPC.TL_videoSizeEmojiMarkup) videoSize).emoji_id, null);
        } else {
            TLRPC.TL_videoSizeStickerMarkup tL_videoSizeStickerMarkup = new TLRPC.TL_videoSizeStickerMarkup();
            TLRPC.TL_messages_stickerSet n0 = nv6.d0(this.currentAccount).n0(tL_videoSizeStickerMarkup.stickerset, false);
            if (n0 != null) {
                for (int i4 = 0; i4 < n0.documents.size(); i4++) {
                    if (n0.documents.get(i4).id == tL_videoSizeStickerMarkup.sticker_id) {
                        document = n0.documents.get(i4);
                    }
                }
            }
            m0(false, 0L, document);
        }
        this.K.F1(obj);
        this.b.setForUser(true);
    }

    public final void s0() {
        CharSequence charSequence;
        boolean j0 = j0();
        if (this.x != j0) {
            o51 o51Var = this.y;
            this.x = j0;
            if (j0) {
                charSequence = this.w;
            } else {
                charSequence = this.s;
            }
            o51Var.i(charSequence, true, true);
        }
    }
}
