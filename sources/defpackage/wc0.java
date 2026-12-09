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
public final class wc0 extends e {
    public static final int[][] d0 = {new int[]{-11302949, -11562789, -10430789, -11480359}, new int[]{-11229725, -12014137, -10234219, -10819908}, new int[]{-12927610, -11158198, -3355566, -5191850}, new int[]{-8164117, -5281560, -2200166, -2525971}, new int[]{-1287263, -1350281, -1337532, -885148}, new int[]{-1419145, -1936819, -742839, -1014448}, new int[]{-1017772, -1212871, -998847, -1003446}};
    public static final int[][] e0 = {new int[]{-7035984, -9667705}, new int[]{-1334949, -6199504}, new int[]{-1525432, -4686800}, new int[]{-11117215, -12893369}, new int[]{-15000805, -16777216}, new int[]{-10588271, -12496267}, new int[]{-5344541, -7842635}, new int[]{-5278276, -7777898}, new int[]{-4036162, -7650428}, new int[]{-2459992, -5351279}, new int[]{-1678221, -5814951}, new int[]{-9659148, -10720532}, new int[]{-12149549, -13731672}, new int[]{-12350279, -13802877}, new int[]{-10046854, -13404051}, new int[]{-8276302, -11822442}, new int[]{-10760507, -13200754}, new int[]{-10496401, -13525130}, new int[]{-1668548, -2862189}, new int[]{-9706766, -10062345}, new int[]{-3838476, -10456076}, new int[]{-1324753, -11225016}, new int[]{-10046854, -13404051}, new int[]{-3492512, -7569348}, new int[]{-5394320, -9732780}, new int[]{-7039865, -9408414}, new int[]{-5202023, -7373198}, new int[]{-3701922, -6397115}, new int[]{-4427695, -6859449}, new int[]{-7379371, -9944001}};
    public FrameLayout E;
    public float F;
    public boolean G;
    public ValueAnimator H;
    public a I;
    public q11 J;
    public sc0 K;
    public kc1 L;
    public boolean M;
    public ValueAnimator N;
    public float O;
    public final Paint P;
    public int Q;
    public boolean R;
    public t7 S;
    public ic0 T;
    public final kt5 U;
    public boolean V;
    public TextView W;
    public TextView X;
    public final mt5 Y;
    public rc0 Z;
    public nc0 a;
    public boolean a0;
    public pc0 b;
    public float b0;
    public int c;
    public ValueAnimator c0;
    public int d;
    public View e;
    public boolean f;
    public boolean h;
    public boolean n;
    public bxb r;
    public CharSequence s;
    public SpannableStringBuilder w;
    public boolean x;
    public l61 y;

    public wc0(mt5 mt5Var, kt5 kt5Var) {
        super(null);
        this.P = new Paint();
        this.R = true;
        this.a0 = false;
        this.b0 = 0.0f;
        this.Y = mt5Var;
        this.U = kt5Var;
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
        int i = nwb.G6;
        lxb.l(aVar, 5, i, null);
        lxb.l(this.actionBar, 1, i, null);
        lxb.l(this.actionBar, 3, nwb.i6, null);
        this.actionBar.setBackButtonDrawable(new oe0(false));
        this.actionBar.setAllowOverlayTitle(false);
        this.actionBar.setTitle(kh6.M0(2131746946, null));
        this.actionBar.setActionBarMenuOnItemClick(new lc0(this, (byte) 0));
        this.actionBar.getTitleTextView().setAlpha(0.0f);
        a aVar2 = new a(getParentActivity(), null);
        this.I = aVar2;
        aVar2.setCastShadows(false);
        this.I.setAddToContainer(false);
        this.I.setOccupyStatusBar(true);
        this.I.setClipChildren(false);
        int o = vo2.o(-1, 60);
        this.I.L(-1, false);
        this.I.setBackButtonDrawable(new oe0(false));
        this.I.setAllowOverlayTitle(false);
        this.I.K(o, false);
        s6 x = this.I.x();
        x.setClipChildren(false);
        kt5 kt5Var = this.U;
        if (kt5Var != null && kt5Var.c == 2) {
            M0 = kh6.M0(2131743994, null);
        } else {
            M0 = kh6.M0(2131745183, null);
        }
        t7 e = x.e(1, M0);
        this.S = e;
        e.setBackground(nwb.f0(o, 3, -1));
        this.I.setActionBarMenuOnItemClick(new lc0(this, (byte) 1));
        this.r = new bxb((byte) 2, getParentActivity(), this);
        mc0 mc0Var = new mc0(this, context);
        mc0Var.setFitsSystemWindows(true);
        lxb.h(nwb.a7, null, mc0Var);
        this.r.setClipChildren(false);
        this.r.setClipToPadding(false);
        this.r.setPadding(0, bm.m, 0, 0);
        this.r.setOrientation(1);
        bxb bxbVar = this.r;
        nc0 nc0Var = new nc0(this, getParentActivity(), mc0Var);
        this.a = nc0Var;
        bxbVar.addView(nc0Var);
        TextView textView = new TextView(getParentActivity());
        this.X = textView;
        textView.setText(kh6.M0(2131752097, null));
        TextView textView2 = this.X;
        int i2 = nwb.y6;
        lxb.X(textView2, i2, null);
        this.X.setTextSize(1, 14.0f);
        this.X.setGravity(17);
        this.r.addView(this.X, k1f.t(-1, -2, 0, 21, 10, 21, 10));
        oc0 oc0Var = new oc0(this, getParentActivity());
        sc0 sc0Var = new sc0(this, getParentActivity());
        this.K = sc0Var;
        oc0Var.addView(sc0Var);
        this.r.addView(oc0Var, k1f.t(-1, 48, 0, 12, 0, 12, 0));
        TextView textView3 = new TextView(getParentActivity());
        this.W = textView3;
        textView3.setText(kh6.M0(2131752089, null));
        lxb.X(this.W, i2, null);
        this.W.setTextSize(1, 14.0f);
        this.W.setGravity(17);
        this.r.addView(this.W, k1f.t(-1, -2, 0, 21, 18, 21, 10));
        pc0 pc0Var = new pc0(this, this, getParentActivity(), getThemedColor(i));
        this.b = pc0Var;
        pc0Var.S = true;
        pc0Var.setAnimationsEnabled(this.fragmentBeginToShow);
        this.b.setClipChildren(false);
        this.r.addView(this.b, k1f.t(-1, -1, 0, 12, 0, 12, 12));
        this.r.setClipChildren(false);
        mc0Var.addView(this.r, k1f.d(-1, -1.0f, 0, 0.0f, 0.0f, 0.0f, 64.0f));
        View view = new View(getParentActivity());
        this.e = view;
        view.setVisibility(8);
        l61 l61Var = new l61(this.resourceProvider, context, true);
        this.y = l61Var;
        l61Var.f();
        this.y.d.r(false, false);
        byte b = this.Y.W;
        if (b == 1) {
            this.s = kh6.M0(2131745203, null);
        } else if (b == 3) {
            this.s = kh6.M0(2131745200, null);
        } else if (b == 2) {
            this.s = kh6.M0(2131745189, null);
        } else if (kt5Var != null && kt5Var.c == 2) {
            this.s = kh6.M0(2131743994, null);
        } else {
            this.s = kh6.M0(2131745187, null);
        }
        this.s = new SpannableStringBuilder(this.s);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(this.s);
        spannableStringBuilder.append((CharSequence) " l");
        spannableStringBuilder.setSpan(new wo2(2131232252, 0), spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
        this.w = spannableStringBuilder;
        this.x = false;
        this.y.i(this.s, false, true);
        this.y.setOnClickListener(new k1(this, (byte) 15));
        this.E = new FrameLayout(context);
        mc0Var.addView(this.y, k1f.d(-1, 48.0f, 80, 16.0f, 16.0f, 16.0f, 16.0f));
        mc0Var.addView(this.E, k1f.d(-1, 80.0f, 80, 8.0f, 16.0f, 8.0f, 64.0f));
        mc0Var.addView(this.actionBar);
        mc0Var.addView(this.I);
        mc0Var.addView(this.e, k1f.c(-1.0f, -1));
        kc1 kc1Var = new kc1(mc0Var);
        this.L = kc1Var;
        kc1Var.h = new gc0(this, (byte) 0);
        this.fragmentView = mc0Var;
        return mc0Var;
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
            String M0 = kh6.M0(2131746944, null);
            de deVar = alertDialog$Builder.a;
            deVar.U = M0;
            deVar.S = kh6.M0(2131751363, null);
            alertDialog$Builder.j(kh6.M0(2131747246, null), new hc0(this, (byte) 1));
            alertDialog$Builder.g(kh6.M0(2131752563, null), null);
            showDialog(deVar);
            deVar.i();
            return;
        }
        finishFragment();
    }

    @Override
    public final boolean isLightStatusBar() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wc0.isLightStatusBar():boolean");
    }

    @Override
    public final boolean isSwipeBackEnabled(MotionEvent motionEvent) {
        return false;
    }

    public final boolean j0() {
        if (njc.h(this.currentAccount).p()) {
            return false;
        }
        nc0 nc0Var = this.a;
        rc0 rc0Var = nc0Var.h;
        if ((rc0Var == null || !rc0Var.b) && !nc0Var.n) {
            return false;
        }
        return true;
    }

    public final void k0() {
        int i;
        File file;
        hu6 hu6Var;
        if (this.a.getImageReceiver() != null && this.a.getImageReceiver().C()) {
            if (j0()) {
                new m41(this.E, this.resourceProvider).Q(2131624214, 36, bm.Q2(kh6.M0(2131746733, null), -1, 2, new gc0(this, (byte) 1), null)).j();
                return;
            }
            q11 q11Var = this.J;
            if (q11Var != null) {
                nc0 nc0Var = this.a;
                rc0 rc0Var = nc0Var.h;
                long j = nc0Var.a;
                TLRPC.Document document = nc0Var.b;
                wc0 wc0Var = (wc0) q11Var.c;
                boolean z = ChatAttachAlertPhotoLayout.J1;
                f32 f32Var = ((ChatAttachAlertPhotoLayout) q11Var.b).d;
                HashMap hashMap = ChatAttachAlertPhotoLayout.L1;
                hashMap.clear();
                Bitmap createBitmap = Bitmap.createBitmap(800, 800, Bitmap.Config.ARGB_8888);
                Canvas canvas = new Canvas(createBitmap);
                r65 r65Var = new r65();
                if (rc0Var != null) {
                    i = 0;
                    r65Var.d(rc0Var.c, rc0Var.d, rc0Var.e, rc0Var.f);
                } else {
                    i = 0;
                    int[] iArr = d0[0];
                    r65Var.d(iArr[0], iArr[1], iArr[2], iArr[3]);
                }
                r65Var.b(0.0f, 0.0f, 800.0f, 800.0f);
                canvas.drawRect(0.0f, 0.0f, 800.0f, 800.0f, r65Var.c);
                File A = hf4.A(4);
                StringBuilder sb = new StringBuilder();
                byte b = 4;
                sb.append(bna.p());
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
                ImageReceiver imageReceiver = nc0Var.getImageReceiver();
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
                        imageReceiver.y().J(0, false, true);
                    } else {
                        file = file2;
                    }
                    imageReceiver.i0(120.0f, 120.0f, 560.0f, 560.0f);
                    imageReceiver.q0(72);
                    imageReceiver.h(canvas, null);
                }
                File file3 = new File(hf4.A(4), bna.p() + "avatar_background.png");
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
                if (nc0Var.getImageReceiver().m() == null && nc0Var.getImageReceiver().y() == null) {
                    hu6Var = new hu6(0, file3.getPath(), 0, false, 0, 0);
                } else {
                    hu6Var = new hu6(0, file.getPath(), 0, false, 0, 0);
                    hu6Var.c = file3.getPath();
                    if (nc0Var.a != 0) {
                        TLRPC.TL_videoSizeEmojiMarkup tL_videoSizeEmojiMarkup = new TLRPC.TL_videoSizeEmojiMarkup();
                        tL_videoSizeEmojiMarkup.emoji_id = nc0Var.a;
                        tL_videoSizeEmojiMarkup.background_colors.add(Integer.valueOf(nc0Var.h.c));
                        int i2 = nc0Var.h.d;
                        if (i2 != 0) {
                            tL_videoSizeEmojiMarkup.background_colors.add(Integer.valueOf(i2));
                        }
                        int i3 = nc0Var.h.e;
                        if (i3 != 0) {
                            tL_videoSizeEmojiMarkup.background_colors.add(Integer.valueOf(i3));
                        }
                        int i4 = nc0Var.h.f;
                        if (i4 != 0) {
                            tL_videoSizeEmojiMarkup.background_colors.add(Integer.valueOf(i4));
                        }
                        hu6Var.S = tL_videoSizeEmojiMarkup;
                    } else if (nc0Var.b != null) {
                        TLRPC.TL_videoSizeStickerMarkup tL_videoSizeStickerMarkup = new TLRPC.TL_videoSizeStickerMarkup();
                        TLRPC.Document document2 = nc0Var.b;
                        tL_videoSizeStickerMarkup.sticker_id = document2.id;
                        tL_videoSizeStickerMarkup.stickerset = pa7.j1(document2);
                        tL_videoSizeStickerMarkup.background_colors.add(Integer.valueOf(nc0Var.h.c));
                        int i5 = nc0Var.h.d;
                        if (i5 != 0) {
                            tL_videoSizeStickerMarkup.background_colors.add(Integer.valueOf(i5));
                        }
                        int i6 = nc0Var.h.e;
                        if (i6 != 0) {
                            tL_videoSizeStickerMarkup.background_colors.add(Integer.valueOf(i6));
                        }
                        int i7 = nc0Var.h.f;
                        if (i7 != 0) {
                            tL_videoSizeStickerMarkup.background_colors.add(Integer.valueOf(i7));
                        }
                        hu6Var.S = tL_videoSizeStickerMarkup;
                    }
                    gnc gncVar = new gnc();
                    hu6Var.s = gncVar;
                    gncVar.o = file.getPath();
                    gnc gncVar2 = hu6Var.s;
                    gncVar2.k = 800;
                    gncVar2.l = 800;
                    gncVar2.h = 800;
                    gncVar2.i = 800;
                    gncVar2.I = true;
                    gncVar2.m = -1;
                    gncVar2.t = true;
                    gncVar2.a = 0L;
                    gncVar2.d = 0.0f;
                    gncVar2.b = nc0Var.getDuration();
                    gnc gncVar3 = hu6Var.s;
                    gncVar3.n = 30;
                    gncVar3.c = 0L;
                    long j2 = gncVar3.b;
                    gncVar3.q = (int) ((((float) j2) / 1000.0f) * 115200.0f);
                    gncVar3.r = j2;
                    enc encVar = new enc();
                    encVar.a = (byte) 0;
                    if (document == null) {
                        document = qm.e(njc.t0, j);
                    }
                    if (document != null) {
                        encVar.q = 560;
                        encVar.r = 560;
                        encVar.f = 0.7f;
                        encVar.g = 0.7f;
                        encVar.c = 0.15f;
                        encVar.d = 0.15f;
                        encVar.B = document;
                        encVar.C = null;
                        hf4.H(njc.t0);
                        encVar.j = hf4.L(document, null, true, true).getAbsolutePath();
                        encVar.s = 0.13f;
                        if (pa7.L2(document, true) || pa7.O4(document)) {
                            boolean L2 = pa7.L2(document, true);
                            byte b2 = encVar.b;
                            if (L2) {
                                b = 1;
                            }
                            encVar.b = (byte) (b2 | b);
                        }
                        if (pa7.C4(document)) {
                            encVar.l = -1;
                            encVar.b = (byte) (encVar.b | 8);
                        }
                        hu6Var.s.G = new ArrayList();
                        hu6Var.s.G.add(encVar);
                    }
                }
                hashMap.put(-1, hu6Var);
                ChatAttachAlertPhotoLayout.M1.add(-1);
                f32Var.d3.x0(7, true, false, 0, 0, 0L, f32Var.w0(), false, 0L);
                if (!wc0Var.R) {
                    e eVar = f32Var.k1;
                    if (eVar != null) {
                        eVar.removeSelfFromStack();
                    }
                    wc0Var.finishFragment();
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
            dv7.e().k(dv7.w4, new Object[0]);
        }
        this.H.addUpdateListener(new l30((byte) 1, this, z2));
        this.H.addListener(new y5(this, z, z2, (byte) 2));
        ValueAnimator valueAnimator = this.H;
        if (z3) {
            valueAnimator.setInterpolator(t63.h);
            this.H.setDuration(350L);
            this.H.setStartDelay(150L);
        } else {
            valueAnimator.setInterpolator(t63.f);
            this.H.setDuration(250L);
        }
        this.H.start();
    }

    public final void m0(boolean z, long j, TLRPC.Document document) {
        nc0 nc0Var = this.a;
        nc0Var.a = j;
        nc0Var.b = document;
        int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        uc0 uc0Var = nc0Var.c;
        if (i == 0) {
            uc0Var.setAnimatedEmojiDrawable(null);
            this.a.c.getImageReceiver().Z(ws5.b(document), "100_100", null, null, vr3.f(document, nwb.m6, 0.2f, null), 0L, "tgs", document, 0);
        } else {
            uc0Var.setAnimatedEmojiDrawable(new qm(14, this.currentAccount, j));
            this.a.c.getImageReceiver().f();
        }
        if (this.a.getImageReceiver() != null && this.a.getImageReceiver().m() != null) {
            this.a.getImageReceiver().m().y(0L, true, false);
        }
        if (this.a.getImageReceiver() != null && this.a.getImageReceiver().y() != null) {
            this.a.getImageReceiver().y().J(0, false, true);
        }
        this.n = true;
        s0();
    }

    public final void n0(boolean z, float f) {
        boolean z2;
        this.F = f;
        float f2 = ((this.d - this.c) - bm.m) * f;
        if (this.O == 0.0f) {
            this.r.setTranslationY(f2);
            this.y.setTranslationY(f2);
        }
        this.a.setTranslationY(((-(this.d - this.c)) / 2.0f) * f);
        this.fragmentView.invalidate();
        if (z) {
            nc0 nc0Var = this.a;
            if (f > 0.5f) {
                z2 = true;
            } else {
                z2 = false;
            }
            nc0Var.setExpanded(z2);
        }
    }

    public final void o0(float f) {
        if (this.b0 != f) {
            this.b0 = f;
            int f2 = vo2.f(f, -16777216, -1);
            int o = vo2.o(f2, 60);
            this.I.L(f2, false);
            this.S.setBackground(nwb.f0(o, 3, -1));
        }
    }

    @Override
    public final boolean onBackPressed(boolean z) {
        if (this.n) {
            if (z) {
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                String M0 = kh6.M0(2131746944, null);
                de deVar = alertDialog$Builder.a;
                deVar.U = M0;
                deVar.S = kh6.M0(2131751363, null);
                alertDialog$Builder.j(kh6.M0(2131747246, null), new hc0(this, (byte) 0));
                alertDialog$Builder.g(kh6.M0(2131752563, null), null);
                showDialog(deVar);
                deVar.i();
            }
            return false;
        }
        return super.onBackPressed(z);
    }

    @Override
    public final void onResume() {
        super.onResume();
        bm.Y2(getParentActivity(), getClassGuid());
    }

    public final void p0(long j) {
        nc0 nc0Var = this.a;
        if (nc0Var == 0) {
            return;
        }
        ?? obj = new Object();
        int[] iArr = d0[0];
        obj.c = iArr[0];
        obj.d = iArr[1];
        obj.e = iArr[2];
        obj.f = iArr[3];
        nc0Var.b(obj, false);
        s0();
        nc0 nc0Var2 = this.a;
        nc0Var2.a = j;
        nc0Var2.c.setAnimatedEmojiDrawable(new qm(14, this.currentAccount, j));
        this.K.G1(obj);
        this.b.setForUser(false);
    }

    public final void q0(yc0 yc0Var) {
        rc0 backgroundGradient = yc0Var.getBackgroundGradient();
        nc0 nc0Var = this.a;
        if (nc0Var == null) {
            return;
        }
        nc0Var.b(backgroundGradient, false);
        s0();
        if (yc0Var.getAnimatedEmoji() != null) {
            long h = yc0Var.getAnimatedEmoji().h();
            nc0 nc0Var2 = this.a;
            nc0Var2.a = h;
            nc0Var2.c.setAnimatedEmojiDrawable(new qm(14, this.currentAccount, h));
        }
        this.K.G1(backgroundGradient);
        this.b.setForUser(false);
    }

    public final void r0(TLRPC.VideoSize videoSize) {
        int i;
        int i2;
        int i3;
        ?? obj = new Object();
        obj.c = vo2.o(videoSize.background_colors.get(0).intValue(), 255);
        if (videoSize.background_colors.size() > 1) {
            i = vo2.o(videoSize.background_colors.get(1).intValue(), 255);
        } else {
            i = 0;
        }
        obj.d = i;
        if (videoSize.background_colors.size() > 2) {
            i2 = vo2.o(videoSize.background_colors.get(2).intValue(), 255);
        } else {
            i2 = 0;
        }
        obj.e = i2;
        if (videoSize.background_colors.size() > 3) {
            i3 = vo2.o(videoSize.background_colors.get(3).intValue(), 255);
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
            TLRPC.TL_messages_stickerSet n0 = dy6.d0(this.currentAccount).n0(tL_videoSizeStickerMarkup.stickerset, false);
            if (n0 != null) {
                for (int i4 = 0; i4 < n0.documents.size(); i4++) {
                    if (n0.documents.get(i4).id == tL_videoSizeStickerMarkup.sticker_id) {
                        document = n0.documents.get(i4);
                    }
                }
            }
            m0(false, 0L, document);
        }
        this.K.G1(obj);
        this.b.setForUser(true);
    }

    public final void s0() {
        CharSequence charSequence;
        boolean j0 = j0();
        if (this.x != j0) {
            l61 l61Var = this.y;
            this.x = j0;
            if (j0) {
                charSequence = this.w;
            } else {
                charSequence = this.s;
            }
            l61Var.i(charSequence, true, true);
        }
    }
}
