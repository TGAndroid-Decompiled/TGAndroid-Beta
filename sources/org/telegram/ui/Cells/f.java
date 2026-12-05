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
public abstract class f extends td9 implements nt7 {
    public static final byte[] q3 = new byte[1024];
    public boolean f3;
    public final ms g3;
    public final HashMap h3;
    public final HashMap i3;
    public kvb j3;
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
            jwb.h(lvb.h5, null, this);
        } else {
            jwb.h(lvb.d6, null, this);
        }
        setItemAnimator(null);
        setLayoutAnimation(null);
        ms msVar = new ms((byte) 18);
        this.g3 = msVar;
        setPadding(0, 0, 0, 0);
        setClipToPadding(false);
        msVar.i1(0);
        setLayoutManager(msVar);
        e eVar2 = new e(this, context);
        this.k3 = eVar2;
        setAdapter(eVar2);
        setOnItemClickListener(new hd9() {
            @Override
            public final void c(int i2, View view) {
                kvb kvbVar = ((ThemesHorizontalListCell$InnerThemeView) view).b;
                f fVar = f.this;
                fVar.H1(kvbVar, view);
                int left = view.getLeft();
                int right = view.getRight();
                if (left < 0) {
                    fVar.A0(left - pl.M(8.0f), 0, null);
                } else if (right > fVar.getMeasuredWidth()) {
                    fVar.A0(right - fVar.getMeasuredWidth(), 0, null);
                }
            }
        });
        setOnItemLongClickListener(new jd9() {
            @Override
            public final boolean c(int i2, View view) {
                f.this.I1(((ThemesHorizontalListCell$InnerThemeView) view).b);
                return true;
            }
        });
    }

    public final void F1(kvb kvbVar) {
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            if (childAt instanceof ThemesHorizontalListCell$InnerThemeView) {
                ThemesHorizontalListCell$InnerThemeView themesHorizontalListCell$InnerThemeView = (ThemesHorizontalListCell$InnerThemeView) childAt;
                if (themesHorizontalListCell$InnerThemeView.b == kvbVar && themesHorizontalListCell$InnerThemeView.c()) {
                    themesHorizontalListCell$InnerThemeView.b.V = true;
                    themesHorizontalListCell$InnerThemeView.a();
                }
            }
        }
    }

    public final void G1(int i) {
        kvb B0;
        View view;
        if (i == 0 && (view = (View) getParent()) != null) {
            i = view.getMeasuredWidth();
        }
        if (i != 0) {
            if (this.n3 == 1) {
                B0 = lvb.J;
            } else {
                B0 = lvb.B0();
            }
            this.j3 = B0;
            ArrayList arrayList = this.m3;
            int indexOf = arrayList.indexOf(B0);
            if (indexOf < 0 && (indexOf = this.l3.indexOf(this.j3) + arrayList.size()) < 0) {
                return;
            }
            this.g3.g1(indexOf, (i - pl.M(76.0f)) / 2);
        }
    }

    public final void H1(kvb kvbVar, View view) {
        String str;
        kvb B0;
        boolean z;
        boolean z2;
        TLRPC.TL_theme tL_theme = kvbVar.G;
        if (tL_theme != null) {
            if (kvbVar.V) {
                if (tL_theme.document == null) {
                    org.telegram.ui.ActionBar.e eVar = this.p3;
                    if (eVar != null) {
                        eVar.presentFragment(new lyb(kvbVar, null, true));
                        return;
                    }
                    return;
                }
            } else {
                return;
            }
        }
        SharedPreferences.Editor edit = org.telegram.messenger.a.b.getSharedPreferences("themeconfig", 0).edit();
        if (this.n3 != 1 && !kvbVar.o()) {
            str = "lastDayTheme";
        } else {
            str = "lastDarkTheme";
        }
        edit.putString(str, kvbVar.k());
        edit.commit();
        if (this.n3 == 1) {
            if (kvbVar != lvb.J) {
                if (lvb.I == lvb.J) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                lvb.J = kvbVar;
                if (z2) {
                    lvb.l(true);
                }
            } else {
                return;
            }
        } else if (kvbVar != lvb.B0()) {
            lvb.I1(kvbVar, false, -1, view);
        } else {
            return;
        }
        J1();
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            if (childAt instanceof ThemesHorizontalListCell$InnerThemeView) {
                ThemesHorizontalListCell$InnerThemeView themesHorizontalListCell$InnerThemeView = (ThemesHorizontalListCell$InnerThemeView) childAt;
                if (themesHorizontalListCell$InnerThemeView.b0.n3 == 1) {
                    B0 = lvb.J;
                } else {
                    B0 = lvb.B0();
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
        i14.q(kvbVar, kvbVar.Z);
        if (this.n3 != 1) {
            lvb.K1(this.p3);
        }
    }

    public abstract void J1();

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == rt7.a2) {
            String str = (String) objArr[0];
            File file = (File) objArr[1];
            kvb kvbVar = (kvb) this.h3.get(str);
            if (kvbVar != null) {
                this.h3.remove(str);
                if (this.i3.remove(kvbVar) != null) {
                    Utilities.e.b(new hyb(this, kvbVar, file, (byte) 1));
                } else {
                    F1(kvbVar);
                }
            }
        } else if (i == rt7.b2) {
            this.h3.remove((String) objArr[0]);
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        for (int i = 0; i < 4; i++) {
            rt7.f(i).b(this, rt7.a2);
            rt7.f(i).b(this, rt7.b2);
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        for (int i = 0; i < 4; i++) {
            rt7.f(i).n(this, rt7.a2);
            rt7.f(i).n(this, rt7.b2);
        }
    }

    @Override
    public final void onDraw(Canvas canvas) {
        float M;
        int i;
        super.onDraw(canvas);
        if (this.f3) {
            if (ag6.a0) {
                M = 0.0f;
            } else {
                M = pl.M(20.0f);
            }
            float f = M;
            float measuredHeight = getMeasuredHeight() - 1;
            int measuredWidth = getMeasuredWidth();
            if (ag6.a0) {
                i = pl.M(20.0f);
            } else {
                i = 0;
            }
            canvas.drawLine(f, measuredHeight, measuredWidth - i, getMeasuredHeight() - 1, lvb.j0);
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
        l1();
    }

    public void setDrawDivider(boolean z) {
        this.f3 = z;
    }

    public void I1(kvb kvbVar) {
    }
}
