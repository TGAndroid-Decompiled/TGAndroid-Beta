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
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
public final class xc0 extends e {
    public static final int[][] f0 = {new int[]{-11302949, -11562789, -10430789, -11480359}, new int[]{-11229725, -12014137, -10234219, -10819908}, new int[]{-12927610, -11158198, -3355566, -5191850}, new int[]{-8164117, -5281560, -2200166, -2525971}, new int[]{-1287263, -1350281, -1337532, -885148}, new int[]{-1419145, -1936819, -742839, -1014448}, new int[]{-1017772, -1212871, -998847, -1003446}};
    public static final int[][] g0 = {new int[]{-7035984, -9667705}, new int[]{-1334949, -6199504}, new int[]{-1525432, -4686800}, new int[]{-11117215, -12893369}, new int[]{-15000805, -16777216}, new int[]{-10588271, -12496267}, new int[]{-5344541, -7842635}, new int[]{-5278276, -7777898}, new int[]{-4036162, -7650428}, new int[]{-2459992, -5351279}, new int[]{-1678221, -5814951}, new int[]{-9659148, -10720532}, new int[]{-12149549, -13731672}, new int[]{-12350279, -13802877}, new int[]{-10046854, -13404051}, new int[]{-8276302, -11822442}, new int[]{-10760507, -13200754}, new int[]{-10496401, -13525130}, new int[]{-1668548, -2862189}, new int[]{-9706766, -10062345}, new int[]{-3838476, -10456076}, new int[]{-1324753, -11225016}, new int[]{-10046854, -13404051}, new int[]{-3492512, -7569348}, new int[]{-5394320, -9732780}, new int[]{-7039865, -9408414}, new int[]{-5202023, -7373198}, new int[]{-3701922, -6397115}, new int[]{-4427695, -6859449}, new int[]{-7379371, -9944001}};
    public FrameLayout E;
    public float F;
    public boolean G;
    public ValueAnimator H;
    public n11 I;
    public tc0 J;
    public kc1 K;
    public boolean L;
    public ValueAnimator M;
    public float N;
    public final Paint O;
    public int P;
    public boolean Q;
    public kc0 R;
    public final tu5 S;
    public boolean T;
    public TextView U;
    public TextView V;
    public final vu5 W;
    public int X;
    public final Paint Y;
    public j39 Z;
    public oc0 a;
    public gxa a0;
    public qc0 b;
    public vm0 b0;
    public int c;
    public float c0;
    public int d;
    public final d65 d0;
    public View e;
    public sc0 e0;
    public boolean f;
    public boolean h;
    public boolean n;
    public d1c r;
    public CharSequence s;
    public SpannableStringBuilder w;
    public boolean x;
    public l61 y;

    public xc0(vu5 vu5Var, tu5 tu5Var) {
        super(null);
        this.O = new Paint();
        this.Q = true;
        this.Y = new Paint();
        this.c0 = -1.0f;
        this.d0 = new d65(this);
        this.W = vu5Var;
        this.S = tu5Var;
    }

    @Override
    public final View createView(Context context) {
        String M0;
        this.hasOwnBackground = true;
        this.simpleActionBar.setBackButtonImage(2131231248);
        this.simpleActionBar.setTitle(wi6.M0(2131746873, null));
        this.simpleActionBar.setTitlesAlpha(0.0f);
        this.simpleActionBar.setActionBarMenuOnItemClick(new u8(this, (byte) 6));
        dxa dxaVar = this.simpleActionBar;
        tu5 tu5Var = this.S;
        if (tu5Var != null && tu5Var.c == 2) {
            M0 = wi6.M0(2131743885, null);
        } else {
            M0 = wi6.M0(2131745103, null);
        }
        gxa C = dxaVar.C(1, M0, null, null);
        this.a0 = C;
        C.a(true, false);
        this.a0.c(false, false);
        this.r = new d1c((byte) 2, getParentActivity(), this);
        nc0 nc0Var = new nc0(this, context);
        r1c.h(p0c.U6, null, nc0Var);
        this.r.setClipChildren(false);
        this.r.setClipToPadding(false);
        this.r.setPadding(0, bm.m, 0, 0);
        this.r.setOrientation(1);
        d1c d1cVar = this.r;
        oc0 oc0Var = new oc0(this, getParentActivity(), nc0Var);
        this.a = oc0Var;
        d1cVar.addView(oc0Var);
        TextView textView = new TextView(getParentActivity());
        this.V = textView;
        textView.setText(wi6.M0(2131752095, null));
        TextView textView2 = this.V;
        int i = p0c.s6;
        r1c.X(textView2, i, null);
        this.V.setTextSize(1, 14.0f);
        this.V.setGravity(17);
        this.r.addView(this.V, o6f.t(-1, -2, 0, 21, 10, 21, 10));
        pc0 pc0Var = new pc0(this, getParentActivity());
        tc0 tc0Var = new tc0(this, getParentActivity());
        this.J = tc0Var;
        pc0Var.addView(tc0Var);
        this.r.addView(pc0Var, o6f.t(-1, 48, 0, 12, 0, 12, 0));
        TextView textView3 = new TextView(getParentActivity());
        this.U = textView3;
        textView3.setText(wi6.M0(2131752087, null));
        r1c.X(this.U, i, null);
        this.U.setTextSize(1, 14.0f);
        this.U.setGravity(17);
        this.r.addView(this.U, o6f.t(-1, -2, 0, 21, 18, 21, 10));
        qc0 qc0Var = new qc0(this, this, getParentActivity(), getThemedColor(p0c.A6));
        this.b = qc0Var;
        qc0Var.S = true;
        qc0Var.setAnimationsEnabled(this.fragmentBeginToShow);
        this.b.setClipChildren(false);
        this.r.addView(this.b, o6f.t(-1, -1, 0, 12, 0, 12, 12));
        this.r.setClipChildren(false);
        nc0Var.addView(this.r, o6f.d(-1, -1.0f, 0, 0.0f, 0.0f, 0.0f, 64.0f));
        View view = new View(getParentActivity());
        this.e = view;
        view.setVisibility(8);
        l61 l61Var = new l61(this.resourceProvider, context, true);
        this.y = l61Var;
        l61Var.f();
        this.y.d.r(false, false);
        byte b = this.W.W;
        if (b == 1) {
            this.s = wi6.M0(2131745123, null);
        } else if (b == 3) {
            this.s = wi6.M0(2131745120, null);
        } else if (b == 2) {
            this.s = wi6.M0(2131745109, null);
        } else if (tu5Var != null && tu5Var.c == 2) {
            this.s = wi6.M0(2131743885, null);
        } else {
            this.s = wi6.M0(2131745107, null);
        }
        this.s = new SpannableStringBuilder(this.s);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(this.s);
        spannableStringBuilder.append((CharSequence) " l");
        spannableStringBuilder.setSpan(new gp2(2131232256, 0), spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
        this.w = spannableStringBuilder;
        this.x = false;
        this.y.i(this.s, false, true);
        this.y.setOnClickListener(new k1(this, (byte) 15));
        this.E = new FrameLayout(context);
        nc0Var.addView(this.y, o6f.d(-1, 48.0f, 80, 16.0f, 16.0f, 16.0f, 16.0f));
        nc0Var.addView(this.E, o6f.d(-1, 80.0f, 80, 8.0f, 16.0f, 8.0f, 64.0f));
        oh0 baseSimpleGlass = getBaseSimpleGlass();
        j39 j39Var = new j39(this.glassEngine, baseSimpleGlass);
        this.Z = j39Var;
        j39Var.c(1.0f);
        this.simpleActionBar.setButtonsGlass(this.Z.d);
        this.simpleActionBar.setMenuGlassStroke(false);
        baseSimpleGlass.k(nc0Var, this.simpleActionBar, this.resourceProvider);
        dxa dxaVar2 = this.simpleActionBar;
        j39 j39Var2 = this.Z;
        sm0 sm0Var = j39Var2.e;
        v55 v55Var = j39Var2.f;
        dxaVar2.B0 = sm0Var;
        dxaVar2.C0 = v55Var;
        dxaVar2.setBackground(null);
        this.b0 = v7e.m(this.resourceProvider);
        this.simpleActionBar.setButtonsGlassColorProvider(this.d0);
        baseSimpleGlass.p = new jc0(this, (byte) 0);
        v0();
        nc0Var.addView(this.e, o6f.c(-1.0f, -1));
        kc1 kc1Var = new kc1(nc0Var);
        this.K = kc1Var;
        kc1Var.h = new hc0(this, (byte) 0);
        nc0Var.setClipToPadding(false);
        this.fragmentView = nc0Var;
        return nc0Var;
    }

    @Override
    public final boolean isLightStatusBar() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xc0.isLightStatusBar():boolean");
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override
    public final boolean isSwipeBackEnabled(MotionEvent motionEvent) {
        return false;
    }

    public final void k0() {
        ValueAnimator valueAnimator = this.H;
        if (valueAnimator != null) {
            valueAnimator.removeAllListeners();
            this.H.cancel();
            this.H = null;
        }
    }

    public final boolean l0() {
        if (znc.h(this.currentAccount).p()) {
            return false;
        }
        oc0 oc0Var = this.a;
        sc0 sc0Var = oc0Var.h;
        if ((sc0Var == null || !sc0Var.b) && !oc0Var.n) {
            return false;
        }
        return true;
    }

    public final void m0() {
        int i;
        File file;
        xv6 xv6Var;
        if (this.a.getImageReceiver() != null && this.a.getImageReceiver().B()) {
            if (l0()) {
                new j41(this.E, this.resourceProvider).Q(2131624215, 36, bm.R2(wi6.M0(2131746659, null), -1, 2, new hc0(this, (byte) 1), null)).j();
                return;
            }
            n11 n11Var = this.I;
            if (n11Var != null) {
                oc0 oc0Var = this.a;
                sc0 sc0Var = oc0Var.h;
                long j = oc0Var.a;
                TLRPC.Document document = oc0Var.b;
                xc0 xc0Var = (xc0) n11Var.c;
                boolean z = ChatAttachAlertPhotoLayout.Q1;
                u22 u22Var = ((ChatAttachAlertPhotoLayout) n11Var.b).d;
                HashMap hashMap = ChatAttachAlertPhotoLayout.S1;
                hashMap.clear();
                Bitmap createBitmap = Bitmap.createBitmap(800, 800, Bitmap.Config.ARGB_8888);
                Canvas canvas = new Canvas(createBitmap);
                u75 u75Var = new u75();
                if (sc0Var != null) {
                    i = 0;
                    u75Var.d(sc0Var.c, sc0Var.d, sc0Var.e, sc0Var.f);
                } else {
                    i = 0;
                    int[] iArr = f0[0];
                    u75Var.d(iArr[0], iArr[1], iArr[2], iArr[3]);
                }
                u75Var.b(0.0f, 0.0f, 800.0f, 800.0f);
                canvas.drawRect(0.0f, 0.0f, 800.0f, 800.0f, u75Var.c);
                File B = uf4.B(4);
                StringBuilder sb = new StringBuilder();
                byte b = 4;
                sb.append(hqa.p());
                sb.append("avatar_background.png");
                File file2 = new File(B, sb.toString());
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
                ImageReceiver imageReceiver = oc0Var.getImageReceiver();
                if (imageReceiver.l() != null) {
                    Bitmap p = imageReceiver.l().p();
                    ImageReceiver imageReceiver2 = new ImageReceiver(null);
                    imageReceiver2.d0(p);
                    imageReceiver2.g0(120.0f, 120.0f, 560.0f, 560.0f);
                    imageReceiver2.o0(72);
                    imageReceiver2.g(canvas);
                    imageReceiver2.f();
                    p.recycle();
                    file = file2;
                } else {
                    if (imageReceiver.x() != null) {
                        file = file2;
                        imageReceiver.x().J(0, false, true);
                    } else {
                        file = file2;
                    }
                    imageReceiver.g0(120.0f, 120.0f, 560.0f, 560.0f);
                    imageReceiver.o0(72);
                    imageReceiver.g(canvas);
                }
                File file3 = new File(uf4.B(4), hqa.p() + "avatar_background.png");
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
                if (oc0Var.getImageReceiver().l() == null && oc0Var.getImageReceiver().x() == null) {
                    xv6Var = new xv6(0, file3.getPath(), 0, false, 0, 0);
                } else {
                    xv6Var = new xv6(0, file.getPath(), 0, false, 0, 0);
                    xv6Var.c = file3.getPath();
                    if (oc0Var.a != 0) {
                        TLRPC.TL_videoSizeEmojiMarkup tL_videoSizeEmojiMarkup = new TLRPC.TL_videoSizeEmojiMarkup();
                        tL_videoSizeEmojiMarkup.emoji_id = oc0Var.a;
                        tL_videoSizeEmojiMarkup.background_colors.add(Integer.valueOf(oc0Var.h.c));
                        int i2 = oc0Var.h.d;
                        if (i2 != 0) {
                            tL_videoSizeEmojiMarkup.background_colors.add(Integer.valueOf(i2));
                        }
                        int i3 = oc0Var.h.e;
                        if (i3 != 0) {
                            tL_videoSizeEmojiMarkup.background_colors.add(Integer.valueOf(i3));
                        }
                        int i4 = oc0Var.h.f;
                        if (i4 != 0) {
                            tL_videoSizeEmojiMarkup.background_colors.add(Integer.valueOf(i4));
                        }
                        xv6Var.S = tL_videoSizeEmojiMarkup;
                    } else if (oc0Var.b != null) {
                        TLRPC.TL_videoSizeStickerMarkup tL_videoSizeStickerMarkup = new TLRPC.TL_videoSizeStickerMarkup();
                        TLRPC.Document document2 = oc0Var.b;
                        tL_videoSizeStickerMarkup.sticker_id = document2.id;
                        tL_videoSizeStickerMarkup.stickerset = fc7.m1(document2);
                        tL_videoSizeStickerMarkup.background_colors.add(Integer.valueOf(oc0Var.h.c));
                        int i5 = oc0Var.h.d;
                        if (i5 != 0) {
                            tL_videoSizeStickerMarkup.background_colors.add(Integer.valueOf(i5));
                        }
                        int i6 = oc0Var.h.e;
                        if (i6 != 0) {
                            tL_videoSizeStickerMarkup.background_colors.add(Integer.valueOf(i6));
                        }
                        int i7 = oc0Var.h.f;
                        if (i7 != 0) {
                            tL_videoSizeStickerMarkup.background_colors.add(Integer.valueOf(i7));
                        }
                        xv6Var.S = tL_videoSizeStickerMarkup;
                    }
                    fsc fscVar = new fsc();
                    xv6Var.s = fscVar;
                    fscVar.o = file.getPath();
                    fsc fscVar2 = xv6Var.s;
                    fscVar2.k = 800;
                    fscVar2.l = 800;
                    fscVar2.h = 800;
                    fscVar2.i = 800;
                    fscVar2.I = true;
                    fscVar2.m = -1;
                    fscVar2.t = true;
                    fscVar2.a = 0L;
                    fscVar2.d = 0.0f;
                    fscVar2.b = oc0Var.getDuration();
                    fsc fscVar3 = xv6Var.s;
                    fscVar3.n = 30;
                    fscVar3.c = 0L;
                    long j2 = fscVar3.b;
                    fscVar3.q = (int) ((((float) j2) / 1000.0f) * 115200.0f);
                    fscVar3.r = j2;
                    dsc dscVar = new dsc();
                    dscVar.a = (byte) 0;
                    if (document == null) {
                        document = qm.e(znc.t0, j);
                    }
                    if (document != null) {
                        dscVar.q = 560;
                        dscVar.r = 560;
                        dscVar.f = 0.7f;
                        dscVar.g = 0.7f;
                        dscVar.c = 0.15f;
                        dscVar.d = 0.15f;
                        dscVar.B = document;
                        dscVar.C = null;
                        uf4.I(znc.t0);
                        dscVar.j = uf4.M(document, null, true, true).getAbsolutePath();
                        dscVar.s = 0.13f;
                        if (fc7.Q2(document, true) || fc7.Y4(document)) {
                            boolean Q2 = fc7.Q2(document, true);
                            byte b2 = dscVar.b;
                            if (Q2) {
                                b = 1;
                            }
                            dscVar.b = (byte) (b2 | b);
                        }
                        if (fc7.L4(document)) {
                            dscVar.l = -1;
                            dscVar.b = (byte) (dscVar.b | 8);
                        }
                        xv6Var.s.G = new ArrayList();
                        xv6Var.s.G.add(dscVar);
                    }
                }
                hashMap.put(-1, xv6Var);
                ChatAttachAlertPhotoLayout.T1.add(-1);
                u22Var.d3.E0(7, true, false, 0, 0, 0L, u22Var.w0(), false, 0L);
                if (!xc0Var.Q) {
                    e eVar = u22Var.k1;
                    if (eVar != null) {
                        eVar.removeSelfFromStack();
                    }
                    xc0Var.finishFragment();
                }
            }
            if (this.Q) {
                finishFragment();
            }
        }
    }

    public final void n0(boolean z, boolean z2, boolean z3) {
        float f;
        if (this.T) {
            return;
        }
        k0();
        float f2 = this.F;
        if (z) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        this.H = ValueAnimator.ofFloat(f2, f);
        if (z2) {
            this.a.x = this.F;
            xw7.e().k(xw7.z4, new Object[0]);
        }
        this.H.addUpdateListener(new k30((byte) 1, this, z2));
        this.H.addListener(new y5(this, z, z2, (byte) 2));
        ValueAnimator valueAnimator = this.H;
        if (z3) {
            valueAnimator.setInterpolator(a73.h);
            this.H.setDuration(350L);
            this.H.setStartDelay(150L);
        } else {
            valueAnimator.setInterpolator(a73.f);
            this.H.setDuration(250L);
        }
        this.H.start();
    }

    @Override
    public final boolean onBackPressed(boolean z) {
        if (this.n) {
            if (z) {
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                String M0 = wi6.M0(2131746871, null);
                de deVar = alertDialog$Builder.a;
                deVar.U = M0;
                deVar.S = wi6.M0(2131751361, null);
                alertDialog$Builder.j(wi6.M0(2131747173, null), new ic0(this, (byte) 0));
                alertDialog$Builder.g(wi6.M0(2131752564, null), null);
                showDialog(deVar);
                deVar.i();
            }
            return false;
        }
        return super.onBackPressed(z);
    }

    @Override
    public final void onInsets(int i, int i2, int i3, int i4) {
        View view = this.fragmentView;
        if (view != null) {
            view.setPadding(0, 0, 0, Math.max(i4, this.X));
        }
    }

    @Override
    public final bhd onInsetsInternal(View view, bhd bhdVar) {
        this.X = bhdVar.a.f(8).d;
        return super.onInsetsInternal(view, bhdVar);
    }

    @Override
    public final void onResume() {
        super.onResume();
        bm.Z2(getParentActivity(), getClassGuid());
    }

    public final void p0(boolean z, long j, TLRPC.Document document) {
        oc0 oc0Var = this.a;
        oc0Var.a = j;
        oc0Var.b = document;
        int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        vc0 vc0Var = oc0Var.c;
        if (i == 0) {
            vc0Var.setAnimatedEmojiDrawable(null);
            this.a.c.getImageReceiver().X(gu5.b(document), "100_100", null, null, os3.f(document, p0c.g6, 0.2f, null), 0L, "tgs", document, 0);
        } else {
            vc0Var.setAnimatedEmojiDrawable(new qm(14, this.currentAccount, j));
            this.a.c.getImageReceiver().f();
        }
        if (this.a.getImageReceiver() != null && this.a.getImageReceiver().l() != null) {
            this.a.getImageReceiver().l().y(0L, true, false);
        }
        if (this.a.getImageReceiver() != null && this.a.getImageReceiver().x() != null) {
            this.a.getImageReceiver().x().J(0, false, true);
        }
        this.n = true;
        u0();
    }

    public final void q0(boolean z, float f) {
        boolean z2;
        this.F = f;
        float f2 = ((this.d - this.c) - bm.m) * f;
        if (this.N == 0.0f) {
            this.r.setTranslationY(f2);
            this.y.setTranslationY(f2);
        }
        this.a.setTranslationY(((-(this.d - this.c)) / 2.0f) * f);
        this.fragmentView.invalidate();
        if (z) {
            oc0 oc0Var = this.a;
            if (f > 0.5f) {
                z2 = true;
            } else {
                z2 = false;
            }
            oc0Var.setExpanded(z2);
        }
    }

    public final void r0(long j) {
        oc0 oc0Var = this.a;
        if (oc0Var == 0) {
            return;
        }
        ?? obj = new Object();
        int[] iArr = f0[0];
        obj.c = iArr[0];
        obj.d = iArr[1];
        obj.e = iArr[2];
        obj.f = iArr[3];
        oc0Var.b(obj, false);
        u0();
        oc0 oc0Var2 = this.a;
        oc0Var2.a = j;
        oc0Var2.c.setAnimatedEmojiDrawable(new qm(14, this.currentAccount, j));
        this.J.H1(obj);
        this.b.setForUser(false);
    }

    public final void s0(zc0 zc0Var) {
        sc0 backgroundGradient = zc0Var.getBackgroundGradient();
        oc0 oc0Var = this.a;
        if (oc0Var == null) {
            return;
        }
        oc0Var.b(backgroundGradient, false);
        u0();
        if (zc0Var.getAnimatedEmoji() != null) {
            long h = zc0Var.getAnimatedEmoji().h();
            oc0 oc0Var2 = this.a;
            oc0Var2.a = h;
            oc0Var2.c.setAnimatedEmojiDrawable(new qm(14, this.currentAccount, h));
        }
        this.J.H1(backgroundGradient);
        this.b.setForUser(false);
    }

    public final void t0(TLRPC.VideoSize videoSize) {
        int i;
        int i2;
        int i3;
        ?? obj = new Object();
        obj.c = fp2.p(videoSize.background_colors.get(0).intValue(), 255);
        if (videoSize.background_colors.size() > 1) {
            i = fp2.p(videoSize.background_colors.get(1).intValue(), 255);
        } else {
            i = 0;
        }
        obj.d = i;
        if (videoSize.background_colors.size() > 2) {
            i2 = fp2.p(videoSize.background_colors.get(2).intValue(), 255);
        } else {
            i2 = 0;
        }
        obj.e = i2;
        if (videoSize.background_colors.size() > 3) {
            i3 = fp2.p(videoSize.background_colors.get(3).intValue(), 255);
        } else {
            i3 = 0;
        }
        obj.f = i3;
        this.a.b(obj, false);
        u0();
        TLRPC.Document document = null;
        if (videoSize instanceof TLRPC.TL_videoSizeEmojiMarkup) {
            p0(false, ((TLRPC.TL_videoSizeEmojiMarkup) videoSize).emoji_id, null);
        } else {
            TLRPC.TL_videoSizeStickerMarkup tL_videoSizeStickerMarkup = new TLRPC.TL_videoSizeStickerMarkup();
            TLRPC.TL_messages_stickerSet o0 = uz6.e0(this.currentAccount).o0(tL_videoSizeStickerMarkup.stickerset, false);
            if (o0 != null) {
                for (int i4 = 0; i4 < o0.documents.size(); i4++) {
                    if (o0.documents.get(i4).id == tL_videoSizeStickerMarkup.sticker_id) {
                        document = o0.documents.get(i4);
                    }
                }
            }
            p0(false, 0L, document);
        }
        this.J.H1(obj);
        this.b.setForUser(true);
    }

    public final void u0() {
        CharSequence charSequence;
        boolean l0 = l0();
        if (this.x != l0) {
            l61 l61Var = this.y;
            this.x = l0;
            if (l0) {
                charSequence = this.w;
            } else {
                charSequence = this.s;
            }
            l61Var.i(charSequence, true, true);
        }
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }

    public final void v0() {
        oc0 oc0Var;
        float f;
        j39 j39Var = this.Z;
        if (j39Var != null && (oc0Var = this.a) != null) {
            if (this.T) {
                f = 0.0f;
            } else {
                f = oc0Var.s.c * (1.0f - this.N);
            }
            float f2 = 1.0f - f;
            boolean z = false;
            if (this.c0 != f2) {
                this.c0 = f2;
                if (j39Var.m != f2) {
                    j39Var.m = f2;
                    j39Var.b();
                }
                this.simpleActionBar.b0(fp2.f(f, getThemedColor(p0c.A6), -1), false);
                this.simpleActionBar.f0();
            }
            gxa gxaVar = this.a0;
            if (f > 0.5f) {
                z = true;
            }
            gxaVar.c(z, true);
        }
    }
}
