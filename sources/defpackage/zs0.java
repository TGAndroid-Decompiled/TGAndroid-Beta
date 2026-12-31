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
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;
import org.telegram.utils.twidget.z;
public final class zs0 extends e implements ss7 {
    public static final t43 I = new t43(0.2d, 0.1d, 0.35d, 0.9d);
    public final RectF H;
    public final long a;
    public t8d b;
    public o2a c;
    public at0 d;
    public ys0 e;
    public woa f;
    public boolean h;
    public final vs0 n;
    public float r;
    public sq s;
    public boolean w;
    public float x;
    public AnimatorSet y;

    public zs0(Bundle bundle) {
        super(bundle);
        this.n = new vs0(this, (byte) 0);
        this.r = -1.0f;
        this.x = 1.0f;
        this.H = new RectF();
        this.a = bundle.getLong("user_id");
        this.hasOwnBackground = true;
    }

    public static zs0 m0(int i, long j) {
        s8d b2 = gg7.w1(i).b2(Long.valueOf(j));
        if (b2 != null && b2.bot && !z.a()) {
            t8d c2 = gg7.w1(i).c2(j);
            boolean z = n21.a;
            if (c2 != null && c2.bot_profile_widget != null) {
                return new zs0(dd8.i(j, "user_id"));
            }
            return null;
        }
        return null;
    }

    public static void r0(View view, int[] iArr, RectF rectF) {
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
        this.simpleActionBar.setBackButtonImage(2131231249);
        this.simpleActionBar.setActionBarMenuOnItemClick(new u8(this, (byte) 10));
        woa a = this.simpleActionBar.E().a(0, 2131231253);
        this.f = a;
        a.setContentDescription(rf6.M0(2131754834, null));
        this.f.e(1, 2131232200, rf6.M0(2131752949, null));
        this.f.e(2, 2131232128, rf6.M0(2131752955, null));
        this.f.e(3, 2131232369, rf6.M0(2131745365, null));
        this.f.e(4, 2131232271, rf6.M0(2131747915, null));
        this.f.e(5, 2131232427, rf6.M0(2131743262, null));
        this.f.e(6, 2131232378, rf6.M0(2131752925, null));
        this.f.e(7, 2131232083, rf6.M0(2131752950, null));
        this.f.e(8, 2131232357, rf6.M0(2131752938, null));
        this.f.e(9, 2131231874, rf6.M0(2131752956, null));
        this.f.e(10, 2131232348, rf6.M0(2131745760, null));
        w0();
        this.c = new o2a(this, context);
        this.d = new at0(context, this.currentAccount, this.a, getResourceProvider(), new tm6(this, (byte) 9));
        o2a o2aVar = this.c;
        uf0 uf0Var = new uf0(this, (byte) 14);
        WeakHashMap weakHashMap = fqf.a;
        xpf.i(o2aVar, uf0Var);
        this.c.addView(this.d, g2i.c(-1.0f, -1));
        this.fragmentView = this.c;
        xh0 baseSimpleGlass = getBaseSimpleGlass();
        baseSimpleGlass.k(this.c, this.simpleActionBar, getResourceProvider());
        baseSimpleGlass.p = new xc0(this, (byte) 1);
        this.simpleActionBar.setBackground(null);
        ys0 ys0Var = new ys0(this, context, baseSimpleGlass);
        this.e = ys0Var;
        this.c.addView(ys0Var, g2i.c(-1.0f, -1));
        cn0 cn0Var = this.e.a;
        cn0Var.q(u3h.m(getResourceProvider()));
        cn0Var.r(pm.M(6.0f));
        this.e.c();
        x0();
        return this.fragmentView;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        at0 at0Var;
        if (i == ws7.G0) {
            if (((Long) objArr[0]).longValue() == this.a) {
                this.b = (t8d) objArr[1];
                x0();
                w0();
            }
        } else if (i == 2) {
            ys0 ys0Var = this.e;
            if (ys0Var != null) {
                ys0Var.c();
            }
            w0();
        } else if (i == ws7.r && (at0Var = this.d) != null) {
            at0Var.j();
        }
    }

    @Override
    public final boolean drawEdgeNavigationBar() {
        return false;
    }

    @Override
    public final boolean isLightStatusBar() {
        float f = this.r;
        if (f < 0.0f) {
            f = pm.B(getThemedColor(ave.X5));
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

    public final boolean l0() {
        if (getMessagesController().C0.indexOfKey(this.a) < 0) {
            t8d t8dVar = this.b;
            if (t8dVar == null || !t8dVar.blocked) {
                return false;
            }
            return true;
        }
        return true;
    }

    public final void n0(int i) {
        boolean z;
        String p;
        gg7 messagesController = getMessagesController();
        long j = this.a;
        s8d b2 = messagesController.b2(Long.valueOf(j));
        if (i == -1) {
            finishFragment();
            return;
        }
        boolean z2 = true;
        if (i == 1) {
            presentFragment(new ProfileActivity(dd8.i(j, "user_id"), null));
        } else if (i != 2 && i != 3) {
            if (i != 4) {
                if (i == 5) {
                    z = false;
                } else if (i == 6) {
                    if (b2 == null) {
                        p = null;
                    } else {
                        p = iif.p(b2);
                    }
                    if (!TextUtils.isEmpty(p)) {
                        try {
                            Intent intent = new Intent("android.intent.action.SEND");
                            intent.setType("text/plain");
                            intent.putExtra("android.intent.extra.TEXT", "https://" + getMessagesController().S2 + "/" + p);
                            startActivityForResult(Intent.createChooser(intent, rf6.M0(2131752925, null)), 500);
                            return;
                        } catch (Exception e) {
                            qe4.g(e, true);
                            return;
                        }
                    }
                    return;
                } else if (i == 7 && b2 != null) {
                    sk.r(this, false, null, b2, false, true, false, true, new n(this, b2, (byte) 23));
                    return;
                } else if (i == 8) {
                    vs0 vs0Var = new vs0(this, (byte) 1);
                    if (l0()) {
                        getMessagesController().y5(vs0Var, j);
                        return;
                    } else {
                        vs0Var.run();
                        return;
                    }
                } else if (i == 9) {
                    cv0.l(this.currentAccount, j);
                    return;
                } else if (i == 10) {
                    bg9.z0(this.currentAccount, getParentActivity(), j41.b0(this), j);
                    return;
                } else {
                    return;
                }
            } else {
                z = true;
            }
            getNotificationsController().J(this.a, 0L, z);
            j41.A(this, z, getResourceProvider()).j();
            w0();
        } else {
            if (i != 3) {
                z2 = false;
            }
            o0(z2);
        }
    }

    @Override
    public final boolean needDelayOpenAnimation() {
        return false;
    }

    public final void o0(boolean z) {
        if (q0() != null && !z) {
            finishFragment();
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putLong("user_id", this.a);
        wu1 wu1Var = new wu1(bundle);
        presentFragment(wu1Var);
        if (z) {
            pm.i3(new i00(wu1Var, (byte) 1), 300L);
        }
    }

    @Override
    public final android.animation.AnimatorSet onCustomTransitionAnimation(boolean r15, java.lang.Runnable r16) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zs0.onCustomTransitionAnimation(boolean, java.lang.Runnable):android.animation.AnimatorSet");
    }

    @Override
    public final boolean onFragmentCreate() {
        gg7 messagesController = getMessagesController();
        long j = this.a;
        s8d b2 = messagesController.b2(Long.valueOf(j));
        if (b2 == null) {
            return false;
        }
        t8d c2 = getMessagesController().c2(j);
        this.b = c2;
        if (c2 == null) {
            getMessagesController().i3(b2, this.classGuid, true, null);
        }
        getNotificationCenter().a(this, ws7.G0);
        getNotificationCenter().a(this, 2);
        getNotificationCenter().a(this, ws7.r);
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        getNotificationCenter().n(this, ws7.G0);
        getNotificationCenter().n(this, 2);
        getNotificationCenter().n(this, ws7.r);
        at0 at0Var = this.d;
        if (at0Var != null) {
            at0Var.f();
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
            this.d.j();
        }
        w0();
    }

    @Override
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        super.onTransitionAnimationEnd(z, z2);
        if (z) {
            pm.i3(new vs0(this, (byte) 0), 32L);
        }
    }

    public final void p0(RectF rectF) {
        sq sqVar = this.s;
        if (sqVar != null) {
            RectF rectF2 = (RectF) sqVar.a;
            float f = this.x;
            if (f < 1.0f) {
                rectF.set(pm.V1(rectF2.left, 0.0f, f), pm.V1(rectF2.top, 0.0f, f), pm.V1(rectF2.right, this.c.getWidth(), f), pm.V1(rectF2.bottom, this.c.getHeight(), f));
                return;
            }
        }
        rectF.set(0.0f, 0.0f, this.c.getWidth(), this.c.getHeight());
    }

    public final wu1 q0() {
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
            if (eVar instanceof wu1) {
                wu1 wu1Var = (wu1) eVar;
                if (wu1Var.a() == this.a) {
                    return wu1Var;
                }
            }
        }
        return null;
    }

    public final void s0() {
        if (Build.VERSION.SDK_INT >= 26 && this.c != null && getParentActivity() != null && this.c.isAttachedToWindow()) {
            int[] iArr = new int[2];
            this.c.getLocationInWindow(iArr);
            int max = Math.max(1, this.d.x.top);
            int i = iArr[0];
            Rect rect = new Rect(i, iArr[1], this.c.getWidth() + i, iArr[1] + max);
            if (rect.width() > 0) {
                Bitmap createBitmap = Bitmap.createBitmap(16, 4, Bitmap.Config.ARGB_8888);
                try {
                    PixelCopy.request(getParentActivity().getWindow(), rect, createBitmap, new xl(this, createBitmap, (byte) 1), new Handler(Looper.getMainLooper()));
                } catch (Exception e) {
                    qe4.g(e, true);
                }
            }
        }
    }

    public final float t0() {
        o2a o2aVar;
        RoundedCorner roundedCorner;
        if (Build.VERSION.SDK_INT >= 31 && (o2aVar = this.c) != null && o2aVar.getRootWindowInsets() != null && (roundedCorner = this.c.getRootWindowInsets().getRoundedCorner(0)) != null) {
            return roundedCorner.getRadius();
        }
        return 0.0f;
    }

    public final void u0(float f) {
        float min;
        this.x = f;
        o2a o2aVar = this.c;
        if (o2aVar != null) {
            o2aVar.invalidate();
            this.d.invalidateOutline();
            at0 at0Var = this.d;
            sq sqVar = this.s;
            float f2 = 1.0f;
            if (sqVar != null && !this.w) {
                min = 0.0f;
            } else if (sqVar == null) {
                min = 1.0f;
            } else {
                min = Math.min(1.0f, this.x / 0.22f);
            }
            at0Var.setAlpha(min);
            poa poaVar = this.simpleActionBar;
            if (this.s != null && !this.w) {
                f2 = 0.0f;
            }
            poaVar.setAlpha(f2);
        }
        ys0 ys0Var = this.e;
        if (ys0Var != null) {
            ys0Var.invalidate();
        }
        this.glassEngine.g();
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }

    public final void v0(int i, boolean z) {
        woa woaVar = this.f;
        if (z) {
            woaVar.T(i);
        } else {
            woaVar.u(i);
        }
    }

    public final void w0() {
        if (this.f == null) {
            return;
        }
        boolean t2 = getMessagesController().t2(this.a, 0L, null);
        boolean l0 = l0();
        v0(4, !t2);
        v0(5, t2);
        v0(7, !l0);
        v0(8, l0);
    }

    public final void x0() {
        xmb xmbVar;
        boolean z = n21.a;
        t8d t8dVar = this.b;
        if (t8dVar != null) {
            xmbVar = t8dVar.bot_profile_widget;
        } else {
            xmbVar = null;
        }
        at0 at0Var = this.d;
        if (at0Var != null) {
            if (xmbVar == null) {
                if (t8dVar != null && !this.h && !this.finishing) {
                    this.h = true;
                    Bundle bundle = new Bundle();
                    bundle.putLong("user_id", this.a);
                    presentFragment(new ProfileActivity(bundle, null), true);
                    return;
                }
                return;
            }
            at0Var.setWidget(xmbVar);
            this.d.j();
        }
    }
}
