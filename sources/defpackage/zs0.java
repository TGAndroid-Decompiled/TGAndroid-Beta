package defpackage;

import android.animation.AnimatorSet;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.view.PixelCopy;
import android.view.RoundedCorner;
import android.view.View;
import java.util.List;
import java.util.WeakHashMap;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_bots;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;
import org.telegram.utils.twidget.z;
public final class zs0 extends e implements zu7 {
    public static final t63 F = new t63(0.2d, 0.1d, 0.35d, 0.9d);
    public final RectF E;
    public final long a;
    public TLRPC.UserFull b;
    public pu c;
    public at0 d;
    public ys0 e;
    public eua f;
    public boolean h;
    public final ts0 n;
    public float r;
    public dq s;
    public boolean w;
    public float x;
    public AnimatorSet y;

    public zs0(Bundle bundle) {
        super(bundle);
        this.n = new ts0(this, (byte) 0);
        this.r = -1.0f;
        this.x = 1.0f;
        this.E = new RectF();
        this.a = bundle.getLong("user_id");
        this.hasOwnBackground = true;
    }

    public static zs0 f0(int i, long j) {
        TLRPC.User X1 = xi7.s1(i).X1(Long.valueOf(j));
        if (X1 != null && X1.bot && !z.a()) {
            TLRPC.UserFull Y1 = xi7.s1(i).Y1(j);
            boolean z = o21.a;
            if (Y1 != null && Y1.bot_profile_widget != null) {
                return new zs0(j07.k(j, "user_id"));
            }
            return null;
        }
        return null;
    }

    public static void k0(View view, int[] iArr, RectF rectF) {
        if (view == null) {
            return;
        }
        int[] iArr2 = new int[2];
        view.getLocationInWindow(iArr2);
        int i = iArr2[0] - iArr[0];
        rectF.set(i, iArr2[1] - iArr[1], view.getWidth() + i, view.getHeight() + (iArr2[1] - iArr[1]));
    }

    @Override
    public final View createView(Context context) {
        this.simpleActionBar.setBackButtonImage(2131231246);
        this.simpleActionBar.setActionBarMenuOnItemClick(new t8(this, (byte) 9));
        eua a = this.simpleActionBar.E().a(0, 2131231250);
        this.f = a;
        a.setContentDescription(kh6.M0(2131754834, null));
        this.f.e(1, 2131232195, kh6.M0(2131752980, null));
        this.f.e(2, 2131232123, kh6.M0(2131752986, null));
        this.f.e(3, 2131232364, kh6.M0(2131745500, null));
        this.f.e(4, 2131232266, kh6.M0(2131748049, null));
        this.f.e(5, 2131232422, kh6.M0(2131743437, null));
        this.f.e(6, 2131232373, kh6.M0(2131752956, null));
        this.f.e(7, 2131232078, kh6.M0(2131752981, null));
        this.f.e(8, 2131232352, kh6.M0(2131752969, null));
        this.f.e(9, 2131231869, kh6.M0(2131752987, null));
        this.f.e(10, 2131232343, kh6.M0(2131745895, null));
        p0();
        this.c = new pu(this, context);
        this.d = new at0(context, this.currentAccount, this.a, getResourceProvider(), new ws0(this));
        pu puVar = this.c;
        lh0 lh0Var = new lh0(this, (byte) 12);
        WeakHashMap weakHashMap = aqc.a;
        spc.i(puVar, lh0Var);
        this.c.addView(this.d, k1f.c(-1.0f, -1));
        this.fragmentView = this.c;
        nh0 baseSimpleGlass = getBaseSimpleGlass();
        baseSimpleGlass.k(this.c, this.simpleActionBar, getResourceProvider());
        baseSimpleGlass.p = new us0(this, (byte) 0);
        this.simpleActionBar.setBackground(null);
        ys0 ys0Var = new ys0(this, context, baseSimpleGlass);
        this.e = ys0Var;
        this.c.addView(ys0Var, k1f.c(-1.0f, -1));
        qm0 qm0Var = this.e.a;
        qm0Var.q(v2e.l(getResourceProvider()));
        qm0Var.r(bm.M(6.0f));
        this.e.c();
        q0();
        return this.fragmentView;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        at0 at0Var;
        if (i == dv7.G0) {
            if (((Long) objArr[0]).longValue() == this.a) {
                this.b = (TLRPC.UserFull) objArr[1];
                q0();
                p0();
            }
        } else if (i == 2) {
            ys0 ys0Var = this.e;
            if (ys0Var != null) {
                ys0Var.c();
            }
            p0();
        } else if (i == dv7.r && (at0Var = this.d) != null) {
            at0Var.k();
        }
    }

    @Override
    public final boolean drawEdgeNavigationBar() {
        return false;
    }

    public final boolean e0() {
        if (getMessagesController().z0.indexOfKey(this.a) < 0) {
            TLRPC.UserFull userFull = this.b;
            if (userFull == null || !userFull.blocked) {
                return false;
            }
            return true;
        }
        return true;
    }

    public final void g0(int i) {
        boolean z;
        String p;
        xi7 messagesController = getMessagesController();
        long j = this.a;
        TLRPC.User X1 = messagesController.X1(Long.valueOf(j));
        if (i == -1) {
            finishFragment();
            return;
        }
        boolean z2 = true;
        if (i == 1) {
            presentFragment(new ProfileActivity(j07.k(j, "user_id"), null));
        } else if (i != 2 && i != 3) {
            if (i != 4) {
                if (i == 5) {
                    z = false;
                } else if (i == 6) {
                    if (X1 == null) {
                        p = null;
                    } else {
                        p = bkc.p(X1);
                    }
                    if (!TextUtils.isEmpty(p)) {
                        try {
                            Intent intent = new Intent("android.intent.action.SEND");
                            intent.setType("text/plain");
                            intent.putExtra("android.intent.extra.TEXT", "https://" + getMessagesController().P2 + "/" + p);
                            startActivityForResult(Intent.createChooser(intent, kh6.M0(2131752956, null)), 500);
                            return;
                        } catch (Exception e) {
                            mf4.g(e, true);
                            return;
                        }
                    }
                    return;
                } else if (i == 7 && X1 != null) {
                    dk.r(this, false, null, X1, false, true, false, true, new o(this, X1, (byte) 23));
                    return;
                } else if (i == 8) {
                    ts0 ts0Var = new ts0(this, (byte) 1);
                    if (e0()) {
                        getMessagesController().u5(ts0Var, j);
                        return;
                    } else {
                        ts0Var.run();
                        return;
                    }
                } else if (i == 9) {
                    fv0.l(this.currentAccount, j);
                    return;
                } else if (i == 10) {
                    tj9.z0(this.currentAccount, getParentActivity(), m41.b0(this), j);
                    return;
                } else {
                    return;
                }
            } else {
                z = true;
            }
            getNotificationsController().G(this.a, 0L, z);
            m41.A(this, z, getResourceProvider()).j();
            p0();
        } else {
            if (i != 3) {
                z2 = false;
            }
            h0(z2);
        }
    }

    public final void h0(boolean z) {
        if (j0() != null && !z) {
            finishFragment();
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putLong("user_id", this.a);
        kw1 kw1Var = new kw1(bundle);
        presentFragment(kw1Var);
        if (z) {
            bm.g3(new xz(kw1Var, (byte) 1), 300L);
        }
    }

    public final void i0(RectF rectF) {
        dq dqVar = this.s;
        if (dqVar != null) {
            RectF rectF2 = (RectF) dqVar.a;
            float f = this.x;
            if (f < 1.0f) {
                rectF.set(bm.U1(rectF2.left, 0.0f, f), bm.U1(rectF2.top, 0.0f, f), bm.U1(rectF2.right, this.c.getWidth(), f), bm.U1(rectF2.bottom, this.c.getHeight(), f));
                return;
            }
        }
        rectF.set(0.0f, 0.0f, this.c.getWidth(), this.c.getHeight());
    }

    @Override
    public final boolean isLightStatusBar() {
        float f = this.r;
        if (f < 0.0f) {
            f = bm.B(getThemedColor(nwb.d6));
        }
        if (f > 0.721f) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final kw1 j0() {
        int indexOf;
        e eVar;
        if (getParentLayout() != null) {
            List fragmentStack = getParentLayout().getFragmentStack();
            if (fragmentStack == null) {
                indexOf = -1;
            } else {
                indexOf = fragmentStack.indexOf(this);
            }
            if (indexOf > 0) {
                eVar = (e) fragmentStack.get(indexOf - 1);
            } else {
                eVar = null;
            }
            if (eVar instanceof kw1) {
                kw1 kw1Var = (kw1) eVar;
                if (kw1Var.a() == this.a) {
                    return kw1Var;
                }
            }
        }
        return null;
    }

    public final void l0() {
        if (Build.VERSION.SDK_INT >= 26 && this.c != null && getParentActivity() != null && this.c.isAttachedToWindow()) {
            int[] iArr = new int[2];
            this.c.getLocationInWindow(iArr);
            int max = Math.max(1, this.d.x.top);
            int i = iArr[0];
            Rect rect = new Rect(i, iArr[1], this.c.getWidth() + i, iArr[1] + max);
            if (rect.width() > 0) {
                Bitmap createBitmap = Bitmap.createBitmap(16, 4, Bitmap.Config.ARGB_8888);
                try {
                    PixelCopy.request(getParentActivity().getWindow(), rect, createBitmap, new jl(this, createBitmap, (byte) 1), new Handler(Looper.getMainLooper()));
                } catch (Exception e) {
                    mf4.g(e, true);
                }
            }
        }
    }

    public final float m0() {
        pu puVar;
        RoundedCorner roundedCorner;
        if (Build.VERSION.SDK_INT >= 31 && (puVar = this.c) != null && puVar.getRootWindowInsets() != null && (roundedCorner = this.c.getRootWindowInsets().getRoundedCorner(0)) != null) {
            return roundedCorner.getRadius();
        }
        return 0.0f;
    }

    public final void n0(float f) {
        float min;
        this.x = f;
        pu puVar = this.c;
        if (puVar != null) {
            puVar.invalidate();
            this.d.invalidateOutline();
            at0 at0Var = this.d;
            dq dqVar = this.s;
            float f2 = 1.0f;
            if (dqVar != null && !this.w) {
                min = 0.0f;
            } else if (dqVar == null) {
                min = 1.0f;
            } else {
                min = Math.min(1.0f, this.x / 0.22f);
            }
            at0Var.setAlpha(min);
            xta xtaVar = this.simpleActionBar;
            if (this.s != null && !this.w) {
                f2 = 0.0f;
            }
            xtaVar.setAlpha(f2);
        }
        ys0 ys0Var = this.e;
        if (ys0Var != null) {
            ys0Var.invalidate();
        }
        this.glassEngine.g();
    }

    @Override
    public final boolean needDelayOpenAnimation() {
        return false;
    }

    public final void o0(int i, boolean z) {
        eua euaVar = this.f;
        if (z) {
            euaVar.S(i);
        } else {
            euaVar.u(i);
        }
    }

    @Override
    public final android.animation.AnimatorSet onCustomTransitionAnimation(boolean r15, java.lang.Runnable r16) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zs0.onCustomTransitionAnimation(boolean, java.lang.Runnable):android.animation.AnimatorSet");
    }

    @Override
    public final boolean onFragmentCreate() {
        xi7 messagesController = getMessagesController();
        long j = this.a;
        TLRPC.User X1 = messagesController.X1(Long.valueOf(j));
        if (X1 == null) {
            return false;
        }
        TLRPC.UserFull Y1 = getMessagesController().Y1(j);
        this.b = Y1;
        if (Y1 == null) {
            getMessagesController().f3(X1, this.classGuid, true, null);
        }
        getNotificationCenter().a(this, dv7.G0);
        getNotificationCenter().a(this, 2);
        getNotificationCenter().a(this, dv7.r);
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        getNotificationCenter().n(this, dv7.G0);
        getNotificationCenter().n(this, 2);
        getNotificationCenter().n(this, dv7.r);
        at0 at0Var = this.d;
        if (at0Var != null) {
            at0Var.c();
        }
        super.onFragmentDestroy();
    }

    @Override
    public final void onPause() {
        super.onPause();
        at0 at0Var = this.d;
        if (at0Var != null) {
            at0Var.setActive(false);
        }
    }

    @Override
    public final void onResume() {
        super.onResume();
        at0 at0Var = this.d;
        if (at0Var != null) {
            at0Var.setActive(true);
            this.d.k();
        }
        p0();
    }

    @Override
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        super.onTransitionAnimationEnd(z, z2);
        if (z) {
            bm.g3(new ts0(this, (byte) 0), 32L);
        }
    }

    public final void p0() {
        if (this.f == null) {
            return;
        }
        boolean p2 = getMessagesController().p2(this.a, 0L, null);
        boolean e0 = e0();
        o0(4, !p2);
        o0(5, p2);
        o0(7, !e0);
        o0(8, e0);
    }

    public final void q0() {
        TL_bots.TL_botProfileWidget tL_botProfileWidget;
        boolean z = o21.a;
        TLRPC.UserFull userFull = this.b;
        if (userFull != null) {
            tL_botProfileWidget = userFull.bot_profile_widget;
        } else {
            tL_botProfileWidget = null;
        }
        at0 at0Var = this.d;
        if (at0Var != null) {
            if (tL_botProfileWidget == null) {
                if (userFull != null && !this.h && !this.finishing) {
                    this.h = true;
                    Bundle bundle = new Bundle();
                    bundle.putLong("user_id", this.a);
                    presentFragment(new ProfileActivity(bundle, null), true);
                    return;
                }
                return;
            }
            at0Var.setWidget(tL_botProfileWidget);
            this.d.k();
        }
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }
}
