package defpackage;

import android.app.Activity;
import android.content.Context;
import android.content.res.TypedArray;
import android.view.View;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.DecelerateInterpolator;
import androidx.appcompat.widget.ActionBarContainer;
import androidx.appcompat.widget.ActionBarContextView;
import androidx.appcompat.widget.ActionBarOverlayLayout;
import androidx.appcompat.widget.Toolbar;
import java.util.ArrayList;
import java.util.WeakHashMap;
public final class x9d implements d8 {
    public static final AccelerateInterpolator x = new AccelerateInterpolator();
    public static final DecelerateInterpolator y = new DecelerateInterpolator();
    public Context a;
    public Context b;
    public ActionBarOverlayLayout c;
    public ActionBarContainer d;
    public yb3 e;
    public ActionBarContextView f;
    public final View g;
    public boolean h;
    public w9d i;
    public w9d j;
    public aj2 k;
    public boolean l;
    public boolean p;
    public boolean q;
    public sqc s;
    public boolean t;
    public final ArrayList m = new ArrayList();
    public int n = 0;
    public boolean o = true;
    public boolean r = true;
    public final v9d u = new v9d(this, (byte) 0);
    public final v9d v = new v9d(this, (byte) 1);
    public final mc9 w = new mc9(this, (byte) 21);

    public x9d(Activity activity, boolean z) {
        View decorView = activity.getWindow().getDecorView();
        b(decorView);
        if (!z) {
            this.g = decorView.findViewById(16908290);
        }
    }

    public final void a(boolean z) {
        qqc i;
        qqc qqcVar;
        long j;
        boolean z2 = this.q;
        if (z) {
            if (!z2) {
                this.q = true;
                ActionBarOverlayLayout actionBarOverlayLayout = this.c;
                if (actionBarOverlayLayout != null) {
                    actionBarOverlayLayout.setShowingForActionMode(true);
                }
                d(false);
            }
        } else if (z2) {
            this.q = false;
            ActionBarOverlayLayout actionBarOverlayLayout2 = this.c;
            if (actionBarOverlayLayout2 != null) {
                actionBarOverlayLayout2.setShowingForActionMode(false);
            }
            d(false);
        }
        ActionBarContainer actionBarContainer = this.d;
        WeakHashMap weakHashMap = zoc.a;
        boolean isLaidOut = actionBarContainer.isLaidOut();
        yb3 yb3Var = this.e;
        if (isLaidOut) {
            if (z) {
                x4c x4cVar = (x4c) yb3Var;
                i = zoc.a(x4cVar.a);
                i.a(0.0f);
                i.c(100L);
                i.d(new w4c(x4cVar, 4));
                qqcVar = this.f.i(0, 200L);
            } else {
                x4c x4cVar2 = (x4c) yb3Var;
                qqc a = zoc.a(x4cVar2.a);
                a.a(1.0f);
                a.c(200L);
                a.d(new w4c(x4cVar2, 0));
                i = this.f.i(8, 100L);
                qqcVar = a;
            }
            sqc sqcVar = new sqc();
            ArrayList arrayList = (ArrayList) sqcVar.c;
            arrayList.add(i);
            View view = (View) i.a.get();
            if (view != null) {
                j = view.animate().getDuration();
            } else {
                j = 0;
            }
            View view2 = (View) qqcVar.a.get();
            if (view2 != null) {
                view2.animate().setStartDelay(j);
            }
            arrayList.add(qqcVar);
            sqcVar.b();
        } else if (z) {
            ((x4c) yb3Var).a.setVisibility(4);
            this.f.setVisibility(0);
        } else {
            ((x4c) yb3Var).a.setVisibility(0);
            this.f.setVisibility(8);
        }
    }

    public final void b(View view) {
        String str;
        yb3 wrapper;
        ActionBarOverlayLayout actionBarOverlayLayout = (ActionBarOverlayLayout) view.findViewById(2131296413);
        this.c = actionBarOverlayLayout;
        if (actionBarOverlayLayout != null) {
            actionBarOverlayLayout.setActionBarVisibilityCallback(this);
        }
        View findViewById = view.findViewById(2131296305);
        if (findViewById instanceof yb3) {
            wrapper = (yb3) findViewById;
        } else if (findViewById instanceof Toolbar) {
            wrapper = ((Toolbar) findViewById).getWrapper();
        } else {
            if (findViewById != null) {
                str = findViewById.getClass().getSimpleName();
            } else {
                str = "null";
            }
            throw new IllegalStateException("Can't make a decor toolbar out of ".concat(str));
        }
        this.e = wrapper;
        this.f = (ActionBarContextView) view.findViewById(2131296313);
        ActionBarContainer actionBarContainer = (ActionBarContainer) view.findViewById(2131296307);
        this.d = actionBarContainer;
        yb3 yb3Var = this.e;
        if (yb3Var != null && this.f != null && actionBarContainer != null) {
            Context context = ((x4c) yb3Var).a.getContext();
            this.a = context;
            if ((((x4c) this.e).b & 4) != 0) {
                this.h = true;
            }
            int i = context.getApplicationInfo().targetSdkVersion;
            this.e.getClass();
            if (!context.getResources().getBoolean(2131034112)) {
                ((x4c) this.e).getClass();
                this.d.setTabContainer(null);
            } else {
                this.d.setTabContainer(null);
                ((x4c) this.e).getClass();
            }
            this.e.getClass();
            ((x4c) this.e).a.setCollapsible(false);
            this.c.setHasNonEmbeddedTabs(false);
            TypedArray obtainStyledAttributes = this.a.obtainStyledAttributes(null, p89.a, 2130968581, 0);
            if (obtainStyledAttributes.getBoolean(14, false)) {
                ActionBarOverlayLayout actionBarOverlayLayout2 = this.c;
                if (actionBarOverlayLayout2.n) {
                    this.t = true;
                    actionBarOverlayLayout2.setHideOnContentScrollEnabled(true);
                } else {
                    xob.c("Action bar must be in overlay mode (Window.FEATURE_OVERLAY_ACTION_BAR) to enable hide on content scroll");
                    return;
                }
            }
            int dimensionPixelSize = obtainStyledAttributes.getDimensionPixelSize(12, 0);
            if (dimensionPixelSize != 0) {
                ActionBarContainer actionBarContainer2 = this.d;
                WeakHashMap weakHashMap = zoc.a;
                roc.h(actionBarContainer2, dimensionPixelSize);
            }
            obtainStyledAttributes.recycle();
            return;
        }
        xob.c(x9d.class.getSimpleName().concat(" can only be used with a compatible window decor layout"));
    }

    public final void c(boolean z) {
        int i;
        if (!this.h) {
            if (z) {
                i = 4;
            } else {
                i = 0;
            }
            x4c x4cVar = (x4c) this.e;
            int i2 = x4cVar.b;
            this.h = true;
            x4cVar.a((i & 4) | (i2 & (-5)));
        }
    }

    public final void d(boolean z) {
        boolean z2;
        int[] iArr;
        int[] iArr2;
        boolean z3 = this.p;
        if (!this.q && z3) {
            z2 = false;
        } else {
            z2 = true;
        }
        boolean z4 = this.r;
        jcb jcbVar = null;
        mc9 mc9Var = this.w;
        View view = this.g;
        if (z2) {
            if (!z4) {
                this.r = true;
                sqc sqcVar = this.s;
                if (sqcVar != null) {
                    sqcVar.a();
                }
                this.d.setVisibility(0);
                int i = this.n;
                v9d v9dVar = this.v;
                if (i == 0 && z) {
                    this.d.setTranslationY(0.0f);
                    float f = -this.d.getHeight();
                    if (z) {
                        this.d.getLocationInWindow(new int[]{0, 0});
                        f -= iArr2[1];
                    }
                    this.d.setTranslationY(f);
                    sqc sqcVar2 = new sqc();
                    ArrayList arrayList = (ArrayList) sqcVar2.c;
                    qqc a = zoc.a(this.d);
                    a.e(0.0f);
                    View view2 = (View) a.a.get();
                    if (view2 != null) {
                        if (mc9Var != null) {
                            jcbVar = new jcb(mc9Var, view2, (byte) 2);
                        }
                        view2.animate().setUpdateListener(jcbVar);
                    }
                    if (!sqcVar2.b) {
                        arrayList.add(a);
                    }
                    if (this.o && view != null) {
                        view.setTranslationY(f);
                        qqc a2 = zoc.a(view);
                        a2.e(0.0f);
                        if (!sqcVar2.b) {
                            arrayList.add(a2);
                        }
                    }
                    boolean z5 = sqcVar2.b;
                    if (!z5) {
                        sqcVar2.d = y;
                    }
                    if (!z5) {
                        sqcVar2.a = 250L;
                    }
                    if (!z5) {
                        sqcVar2.e = v9dVar;
                    }
                    this.s = sqcVar2;
                    sqcVar2.b();
                } else {
                    this.d.setAlpha(1.0f);
                    this.d.setTranslationY(0.0f);
                    if (this.o && view != null) {
                        view.setTranslationY(0.0f);
                    }
                    v9dVar.c();
                }
                ActionBarOverlayLayout actionBarOverlayLayout = this.c;
                if (actionBarOverlayLayout != null) {
                    WeakHashMap weakHashMap = zoc.a;
                    poc.c(actionBarOverlayLayout);
                }
            }
        } else if (z4) {
            this.r = false;
            sqc sqcVar3 = this.s;
            if (sqcVar3 != null) {
                sqcVar3.a();
            }
            int i2 = this.n;
            v9d v9dVar2 = this.u;
            if (i2 == 0 && z) {
                this.d.setAlpha(1.0f);
                this.d.setTransitioning(true);
                sqc sqcVar4 = new sqc();
                ArrayList arrayList2 = (ArrayList) sqcVar4.c;
                float f2 = -this.d.getHeight();
                if (z) {
                    this.d.getLocationInWindow(new int[]{0, 0});
                    f2 -= iArr[1];
                }
                qqc a3 = zoc.a(this.d);
                a3.e(f2);
                View view3 = (View) a3.a.get();
                if (view3 != null) {
                    if (mc9Var != null) {
                        jcbVar = new jcb(mc9Var, view3, (byte) 2);
                    }
                    view3.animate().setUpdateListener(jcbVar);
                }
                if (!sqcVar4.b) {
                    arrayList2.add(a3);
                }
                if (this.o && view != null) {
                    qqc a4 = zoc.a(view);
                    a4.e(f2);
                    if (!sqcVar4.b) {
                        arrayList2.add(a4);
                    }
                }
                boolean z6 = sqcVar4.b;
                if (!z6) {
                    sqcVar4.d = x;
                }
                if (!z6) {
                    sqcVar4.a = 250L;
                }
                if (!z6) {
                    sqcVar4.e = v9dVar2;
                }
                this.s = sqcVar4;
                sqcVar4.b();
                return;
            }
            v9dVar2.c();
        }
    }

    public x9d(qp qpVar) {
        b(qpVar.getWindow().getDecorView());
    }
}
