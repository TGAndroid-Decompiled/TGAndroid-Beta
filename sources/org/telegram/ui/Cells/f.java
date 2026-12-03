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
public abstract class f extends lc9 implements zr7 {
    public static final byte[] q3 = new byte[1024];
    public boolean f3;
    public final ls g3;
    public final HashMap h3;
    public final HashMap i3;
    public vtb j3;
    public final e k3;
    public final ArrayList l3;
    public final ArrayList m3;
    public final byte n3;
    public int o3;
    public final org.telegram.ui.ActionBar.e p3;

    public f(Context context, org.telegram.ui.ActionBar.e eVar, int i, ArrayList arrayList, ArrayList arrayList2) {
        super(context, null);
        this.h3 = new HashMap();
        this.i3 = new HashMap();
        this.l3 = arrayList2;
        this.m3 = arrayList;
        this.n3 = i;
        this.p3 = eVar;
        if (i == 2) {
            uub.h(wtb.h5, null, this);
        } else {
            uub.h(wtb.d6, null, this);
        }
        setItemAnimator(null);
        setLayoutAnimation(null);
        ls lsVar = new ls((byte) 18);
        this.g3 = lsVar;
        setPadding(0, 0, 0, 0);
        setClipToPadding(false);
        lsVar.i1(0);
        setLayoutManager(lsVar);
        e eVar2 = new e(this, context);
        this.k3 = eVar2;
        setAdapter(eVar2);
        setOnItemClickListener(new zb9() {
            @Override
            public final void c(int i2, View view) {
                vtb vtbVar = ((ThemesHorizontalListCell$InnerThemeView) view).b;
                f fVar = f.this;
                fVar.I1(vtbVar, view);
                int left = view.getLeft();
                int right = view.getRight();
                if (left < 0) {
                    fVar.A0(left - ol.M(8.0f), 0, null);
                } else if (right > fVar.getMeasuredWidth()) {
                    fVar.A0(right - fVar.getMeasuredWidth(), 0, null);
                }
            }
        });
        setOnItemLongClickListener(new bc9() {
            @Override
            public final boolean c(int i2, View view) {
                f.this.J1(((ThemesHorizontalListCell$InnerThemeView) view).b);
                return true;
            }
        });
    }

    public final void G1(vtb vtbVar) {
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            if (childAt instanceof ThemesHorizontalListCell$InnerThemeView) {
                ThemesHorizontalListCell$InnerThemeView themesHorizontalListCell$InnerThemeView = (ThemesHorizontalListCell$InnerThemeView) childAt;
                if (themesHorizontalListCell$InnerThemeView.b == vtbVar && themesHorizontalListCell$InnerThemeView.c()) {
                    themesHorizontalListCell$InnerThemeView.b.V = true;
                    themesHorizontalListCell$InnerThemeView.a();
                }
            }
        }
    }

    public final void H1(int i) {
        vtb B0;
        View view;
        if (i == 0 && (view = (View) getParent()) != null) {
            i = view.getMeasuredWidth();
        }
        if (i != 0) {
            if (this.n3 == 1) {
                B0 = wtb.J;
            } else {
                B0 = wtb.B0();
            }
            this.j3 = B0;
            ArrayList arrayList = this.m3;
            int indexOf = arrayList.indexOf(B0);
            if (indexOf < 0 && (indexOf = this.l3.indexOf(this.j3) + arrayList.size()) < 0) {
                return;
            }
            this.g3.g1(indexOf, (i - ol.M(76.0f)) / 2);
        }
    }

    public final void I1(vtb vtbVar, View view) {
        String str;
        vtb B0;
        boolean z;
        boolean z2;
        TLRPC.TL_theme tL_theme = vtbVar.G;
        if (tL_theme != null) {
            if (vtbVar.V) {
                if (tL_theme.document == null) {
                    org.telegram.ui.ActionBar.e eVar = this.p3;
                    if (eVar != null) {
                        eVar.presentFragment(new uwb(vtbVar, null, true));
                        return;
                    }
                    return;
                }
            } else {
                return;
            }
        }
        SharedPreferences.Editor edit = org.telegram.messenger.a.b.getSharedPreferences("themeconfig", 0).edit();
        if (this.n3 != 1 && !vtbVar.o()) {
            str = "lastDayTheme";
        } else {
            str = "lastDarkTheme";
        }
        edit.putString(str, vtbVar.k());
        edit.commit();
        if (this.n3 == 1) {
            if (vtbVar != wtb.J) {
                if (wtb.I == wtb.J) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                wtb.J = vtbVar;
                if (z2) {
                    wtb.l(true);
                }
            } else {
                return;
            }
        } else if (vtbVar != wtb.B0()) {
            wtb.I1(vtbVar, false, -1, view);
        } else {
            return;
        }
        K1();
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            if (childAt instanceof ThemesHorizontalListCell$InnerThemeView) {
                ThemesHorizontalListCell$InnerThemeView themesHorizontalListCell$InnerThemeView = (ThemesHorizontalListCell$InnerThemeView) childAt;
                if (themesHorizontalListCell$InnerThemeView.b0.n3 == 1) {
                    B0 = wtb.J;
                } else {
                    B0 = wtb.B0();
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
        h14.q(vtbVar, vtbVar.Z);
        if (this.n3 != 1) {
            wtb.K1(this.p3);
        }
    }

    public abstract void K1();

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ds7.Y1) {
            String str = (String) objArr[0];
            File file = (File) objArr[1];
            vtb vtbVar = (vtb) this.h3.get(str);
            if (vtbVar != null) {
                this.h3.remove(str);
                if (this.i3.remove(vtbVar) != null) {
                    Utilities.e.c(new iya(this, vtbVar, file, (byte) 29));
                } else {
                    G1(vtbVar);
                }
            }
        } else if (i == ds7.Z1) {
            this.h3.remove((String) objArr[0]);
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        for (int i = 0; i < 4; i++) {
            ds7.f(i).b(this, ds7.Y1);
            ds7.f(i).b(this, ds7.Z1);
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        for (int i = 0; i < 4; i++) {
            ds7.f(i).n(this, ds7.Y1);
            ds7.f(i).n(this, ds7.Z1);
        }
    }

    @Override
    public final void onDraw(Canvas canvas) {
        float M;
        int i;
        super.onDraw(canvas);
        if (this.f3) {
            if (of6.a0) {
                M = 0.0f;
            } else {
                M = ol.M(20.0f);
            }
            float f = M;
            float measuredHeight = getMeasuredHeight() - 1;
            int measuredWidth = getMeasuredWidth();
            if (of6.a0) {
                i = ol.M(20.0f);
            } else {
                i = 0;
            }
            canvas.drawLine(f, measuredHeight, measuredWidth - i, getMeasuredHeight() - 1, wtb.j0);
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
        m1();
    }

    public void setDrawDivider(boolean z) {
        this.f3 = z;
    }

    public void J1(vtb vtbVar) {
    }
}
