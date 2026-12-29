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
public abstract class f extends ch9 implements ax7 {
    public static final byte[] t3 = new byte[1024];
    public boolean i3;
    public final lt j3;
    public final HashMap k3;
    public final HashMap l3;
    public xle m3;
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
            ane.h(yle.b5, null, this);
        } else {
            ane.h(yle.X5, null, this);
        }
        setItemAnimator(null);
        setLayoutAnimation(null);
        lt ltVar = new lt((byte) 18);
        this.j3 = ltVar;
        setPadding(0, 0, 0, 0);
        setClipToPadding(false);
        ltVar.i1(0);
        setLayoutManager(ltVar);
        e eVar2 = new e(this, context);
        this.n3 = eVar2;
        setAdapter(eVar2);
        setOnItemClickListener(new qg9() {
            @Override
            public final void f(int i2, View view) {
                xle xleVar = ((ThemesHorizontalListCell$InnerThemeView) view).b;
                f fVar = f.this;
                fVar.K1(xleVar, view);
                int left = view.getLeft();
                int right = view.getRight();
                if (left < 0) {
                    fVar.C0(left - nm.M(8.0f), 0, null);
                } else if (right > fVar.getMeasuredWidth()) {
                    fVar.C0(right - fVar.getMeasuredWidth(), 0, null);
                }
            }
        });
        setOnItemLongClickListener(new sg9() {
            @Override
            public final boolean f(int i2, View view) {
                f.this.L1(((ThemesHorizontalListCell$InnerThemeView) view).b);
                return true;
            }
        });
    }

    public final void I1(xle xleVar) {
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            if (childAt instanceof ThemesHorizontalListCell$InnerThemeView) {
                ThemesHorizontalListCell$InnerThemeView themesHorizontalListCell$InnerThemeView = (ThemesHorizontalListCell$InnerThemeView) childAt;
                if (themesHorizontalListCell$InnerThemeView.b == xleVar && themesHorizontalListCell$InnerThemeView.c()) {
                    themesHorizontalListCell$InnerThemeView.b.Y = true;
                    themesHorizontalListCell$InnerThemeView.a();
                }
            }
        }
    }

    public final void J1(int i) {
        xle B0;
        View view;
        if (i == 0 && (view = (View) getParent()) != null) {
            i = view.getMeasuredWidth();
        }
        if (i != 0) {
            if (this.q3 == 1) {
                B0 = yle.J;
            } else {
                B0 = yle.B0();
            }
            this.m3 = B0;
            ArrayList arrayList = this.p3;
            int indexOf = arrayList.indexOf(B0);
            if (indexOf < 0 && (indexOf = this.o3.indexOf(this.m3) + arrayList.size()) < 0) {
                return;
            }
            this.j3.g1(indexOf, (i - nm.M(76.0f)) / 2);
        }
    }

    public final void K1(xle xleVar, View view) {
        String str;
        xle B0;
        boolean z;
        boolean z2;
        TLRPC.TL_theme tL_theme = xleVar.J;
        if (tL_theme != null) {
            if (xleVar.Y) {
                if (tL_theme.document == null) {
                    org.telegram.ui.ActionBar.e eVar = this.s3;
                    if (eVar != null) {
                        eVar.presentFragment(new yoe(xleVar, null, true));
                        return;
                    }
                    return;
                }
            } else {
                return;
            }
        }
        SharedPreferences.Editor edit = org.telegram.messenger.a.b.getSharedPreferences("themeconfig", 0).edit();
        if (this.q3 != 1 && !xleVar.o()) {
            str = "lastDayTheme";
        } else {
            str = "lastDarkTheme";
        }
        edit.putString(str, xleVar.k());
        edit.commit();
        if (this.q3 == 1) {
            if (xleVar != yle.J) {
                if (yle.I == yle.J) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                yle.J = xleVar;
                if (z2) {
                    yle.l(true);
                }
            } else {
                return;
            }
        } else if (xleVar != yle.B0()) {
            yle.K1(xleVar, false, -1, view);
        } else {
            return;
        }
        M1();
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            if (childAt instanceof ThemesHorizontalListCell$InnerThemeView) {
                ThemesHorizontalListCell$InnerThemeView themesHorizontalListCell$InnerThemeView = (ThemesHorizontalListCell$InnerThemeView) childAt;
                if (themesHorizontalListCell$InnerThemeView.e0.q3 == 1) {
                    B0 = yle.J;
                } else {
                    B0 = yle.B0();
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
        y24.r(xleVar, xleVar.c0);
        if (this.q3 != 1) {
            yle.M1(this.s3);
        }
    }

    public abstract void M1();

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ex7.a2) {
            String str = (String) objArr[0];
            File file = (File) objArr[1];
            xle xleVar = (xle) this.k3.get(str);
            if (xleVar != null) {
                this.k3.remove(str);
                if (this.l3.remove(xleVar) != null) {
                    Utilities.e.b(new bfb(this, xleVar, file, (byte) 15));
                } else {
                    I1(xleVar);
                }
            }
        } else if (i == ex7.b2) {
            this.k3.remove((String) objArr[0]);
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        for (int i = 0; i < 4; i++) {
            ex7.f(i).b(this, ex7.a2);
            ex7.f(i).b(this, ex7.b2);
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        for (int i = 0; i < 4; i++) {
            ex7.f(i).n(this, ex7.a2);
            ex7.f(i).n(this, ex7.b2);
        }
    }

    @Override
    public final void onDraw(Canvas canvas) {
        float M;
        int i;
        super.onDraw(canvas);
        if (this.i3) {
            if (fj6.a0) {
                M = 0.0f;
            } else {
                M = nm.M(20.0f);
            }
            float f = M;
            float measuredHeight = getMeasuredHeight() - 1;
            int measuredWidth = getMeasuredWidth();
            if (fj6.a0) {
                i = nm.M(20.0f);
            } else {
                i = 0;
            }
            canvas.drawLine(f, measuredHeight, measuredWidth - i, getMeasuredHeight() - 1, yle.h0);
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

    public void L1(xle xleVar) {
    }
}
