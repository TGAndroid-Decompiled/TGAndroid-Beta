package org.telegram.ui.Cells;

import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Canvas;
import android.view.MotionEvent;
import android.view.View;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Components.RadioButton;
public abstract class f extends uo9 implements f38 {
    public static final byte[] t3 = new byte[1024];
    public boolean i3;
    public final au j3;
    public final HashMap k3;
    public final HashMap l3;
    public k8c m3;
    public final e n3;
    public final ArrayList o3;
    public final ArrayList p3;
    public final byte q3;
    public int r3;
    public final org.telegram.ui.ActionBar.e s3;

    public f(Context context, org.telegram.ui.ActionBar.e eVar, int i, ArrayList arrayList, ArrayList arrayList2) {
        super(context, null);
        this.k3 = new HashMap();
        this.l3 = new HashMap();
        this.o3 = arrayList2;
        this.p3 = arrayList;
        this.q3 = i;
        this.s3 = eVar;
        if (i == 2) {
            n9c.h(l8c.b5, null, this);
        } else {
            n9c.h(l8c.X5, null, this);
        }
        setItemAnimator(null);
        setLayoutAnimation(null);
        au auVar = new au((byte) 18);
        this.j3 = auVar;
        setPadding(0, 0, 0, 0);
        setClipToPadding(false);
        auVar.i1(0);
        setLayoutManager(auVar);
        e eVar2 = new e(this, context);
        this.n3 = eVar2;
        setAdapter(eVar2);
        setOnItemClickListener(new io9() {
            @Override
            public final void d(int i2, View view) {
                k8c k8cVar = ((ThemesHorizontalListCell$InnerThemeView) view).b;
                f fVar = f.this;
                fVar.J1(k8cVar, view);
                int left = view.getLeft();
                int right = view.getRight();
                if (left < 0) {
                    fVar.C0(left - cn.M(8.0f), 0, null);
                } else if (right > fVar.getMeasuredWidth()) {
                    fVar.C0(right - fVar.getMeasuredWidth(), 0, null);
                }
            }
        });
        setOnItemLongClickListener(new ko9() {
            @Override
            public final boolean d(int i2, View view) {
                f.this.K1(((ThemesHorizontalListCell$InnerThemeView) view).b);
                return true;
            }
        });
    }

    public final void H1(k8c k8cVar) {
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            if (childAt instanceof ThemesHorizontalListCell$InnerThemeView) {
                ThemesHorizontalListCell$InnerThemeView themesHorizontalListCell$InnerThemeView = (ThemesHorizontalListCell$InnerThemeView) childAt;
                if (themesHorizontalListCell$InnerThemeView.b == k8cVar && themesHorizontalListCell$InnerThemeView.c()) {
                    themesHorizontalListCell$InnerThemeView.b.Y = true;
                    themesHorizontalListCell$InnerThemeView.a();
                }
            }
        }
    }

    public final void I1(int i) {
        k8c B0;
        View view;
        if (i == 0 && (view = (View) getParent()) != null) {
            i = view.getMeasuredWidth();
        }
        if (i != 0) {
            if (this.q3 == 1) {
                B0 = l8c.J;
            } else {
                B0 = l8c.B0();
            }
            this.m3 = B0;
            ArrayList arrayList = this.p3;
            int indexOf = arrayList.indexOf(B0);
            if (indexOf < 0 && (indexOf = this.o3.indexOf(this.m3) + arrayList.size()) < 0) {
                return;
            }
            this.j3.g1(indexOf, (i - cn.M(76.0f)) / 2);
        }
    }

    public final void J1(k8c k8cVar, View view) {
        String str;
        k8c B0;
        boolean z;
        boolean z2;
        TLRPC.TL_theme tL_theme = k8cVar.J;
        if (tL_theme != null) {
            if (k8cVar.Y) {
                if (tL_theme.document == null) {
                    org.telegram.ui.ActionBar.e eVar = this.s3;
                    if (eVar != null) {
                        eVar.presentFragment(new qbc(k8cVar, null, true));
                        return;
                    }
                    return;
                }
            } else {
                return;
            }
        }
        SharedPreferences.Editor edit = org.telegram.messenger.a.b.getSharedPreferences("themeconfig", 0).edit();
        if (this.q3 != 1 && !k8cVar.o()) {
            str = "lastDayTheme";
        } else {
            str = "lastDarkTheme";
        }
        edit.putString(str, k8cVar.k());
        edit.commit();
        if (this.q3 == 1) {
            if (k8cVar != l8c.J) {
                if (l8c.I == l8c.J) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                l8c.J = k8cVar;
                if (z2) {
                    l8c.l(true);
                }
            } else {
                return;
            }
        } else if (k8cVar != l8c.B0()) {
            l8c.K1(k8cVar, false, -1, view);
        } else {
            return;
        }
        L1();
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            if (childAt instanceof ThemesHorizontalListCell$InnerThemeView) {
                ThemesHorizontalListCell$InnerThemeView themesHorizontalListCell$InnerThemeView = (ThemesHorizontalListCell$InnerThemeView) childAt;
                if (themesHorizontalListCell$InnerThemeView.e0.q3 == 1) {
                    B0 = l8c.J;
                } else {
                    B0 = l8c.B0();
                }
                RadioButton radioButton = themesHorizontalListCell$InnerThemeView.a;
                if (themesHorizontalListCell$InnerThemeView.b == B0) {
                    z = true;
                } else {
                    z = false;
                }
                radioButton.a(z, true);
            }
        }
        h64.r(k8cVar, k8cVar.c0);
        if (this.q3 != 1) {
            l8c.M1(this.s3);
        }
    }

    public abstract void L1();

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == j38.a2) {
            String str = (String) objArr[0];
            File file = (File) objArr[1];
            k8c k8cVar = (k8c) this.k3.get(str);
            if (k8cVar != null) {
                this.k3.remove(str);
                if (this.l3.remove(k8cVar) != null) {
                    Utilities.e.b(new fpb(this, k8cVar, file, (byte) 14));
                } else {
                    H1(k8cVar);
                }
            }
        } else if (i == j38.b2) {
            this.k3.remove((String) objArr[0]);
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        for (int i = 0; i < 4; i++) {
            j38.f(i).b(this, j38.a2);
            j38.f(i).b(this, j38.b2);
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        for (int i = 0; i < 4; i++) {
            j38.f(i).n(this, j38.a2);
            j38.f(i).n(this, j38.b2);
        }
    }

    @Override
    public final void onDraw(Canvas canvas) {
        float M;
        int i;
        super.onDraw(canvas);
        if (this.i3) {
            if (xo6.a0) {
                M = 0.0f;
            } else {
                M = cn.M(20.0f);
            }
            float f = M;
            float measuredHeight = getMeasuredHeight() - 1;
            int measuredWidth = getMeasuredWidth();
            if (xo6.a0) {
                i = cn.M(20.0f);
            } else {
                i = 0;
            }
            canvas.drawLine(f, measuredHeight, measuredWidth - i, getMeasuredHeight() - 1, l8c.h0);
        }
    }

    @Override
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (getParent() != null && getParent().getParent() != null) {
            getParent().getParent().requestDisallowInterceptTouchEvent(canScrollHorizontally(-1));
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override
    public void setBackgroundColor(int i) {
        super.setBackgroundColor(i);
        n1();
    }

    public void setDrawDivider(boolean z) {
        this.i3 = z;
    }

    public void K1(k8c k8cVar) {
    }
}
