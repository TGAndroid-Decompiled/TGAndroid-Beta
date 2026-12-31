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
import org.telegram.ui.Components.RadioButton;
public abstract class f extends rb9 implements ss7 {
    public static final byte[] t3 = new byte[1024];
    public boolean i3;
    public final nt j3;
    public final HashMap k3;
    public final HashMap l3;
    public zue m3;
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
            bwe.h(ave.b5, null, this);
        } else {
            bwe.h(ave.X5, null, this);
        }
        setItemAnimator(null);
        setLayoutAnimation(null);
        nt ntVar = new nt((byte) 18);
        this.j3 = ntVar;
        setPadding(0, 0, 0, 0);
        setClipToPadding(false);
        ntVar.i1(0);
        setLayoutManager(ntVar);
        e eVar2 = new e(this, context);
        this.n3 = eVar2;
        setAdapter(eVar2);
        setOnItemClickListener(new fb9() {
            @Override
            public final void f(int i2, View view) {
                zue zueVar = ((ThemesHorizontalListCell$InnerThemeView) view).b;
                f fVar = f.this;
                fVar.K1(zueVar, view);
                int left = view.getLeft();
                int right = view.getRight();
                if (left < 0) {
                    fVar.C0(left - pm.M(8.0f), 0, null);
                } else if (right > fVar.getMeasuredWidth()) {
                    fVar.C0(right - fVar.getMeasuredWidth(), 0, null);
                }
            }
        });
        setOnItemLongClickListener(new hb9() {
            @Override
            public final boolean f(int i2, View view) {
                f.this.L1(((ThemesHorizontalListCell$InnerThemeView) view).b);
                return true;
            }
        });
    }

    public final void I1(zue zueVar) {
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            if (childAt instanceof ThemesHorizontalListCell$InnerThemeView) {
                ThemesHorizontalListCell$InnerThemeView themesHorizontalListCell$InnerThemeView = (ThemesHorizontalListCell$InnerThemeView) childAt;
                if (themesHorizontalListCell$InnerThemeView.b == zueVar && themesHorizontalListCell$InnerThemeView.c()) {
                    themesHorizontalListCell$InnerThemeView.b.Y = true;
                    themesHorizontalListCell$InnerThemeView.a();
                }
            }
        }
    }

    public final void J1(int i) {
        zue B0;
        View view;
        if (i == 0 && (view = (View) getParent()) != null) {
            i = view.getMeasuredWidth();
        }
        if (i != 0) {
            if (this.q3 == 1) {
                B0 = ave.J;
            } else {
                B0 = ave.B0();
            }
            this.m3 = B0;
            ArrayList arrayList = this.p3;
            int indexOf = arrayList.indexOf(B0);
            if (indexOf < 0 && (indexOf = this.o3.indexOf(this.m3) + arrayList.size()) < 0) {
                return;
            }
            this.j3.g1(indexOf, (i - pm.M(76.0f)) / 2);
        }
    }

    public final void K1(zue zueVar, View view) {
        String str;
        zue B0;
        boolean z;
        boolean z2;
        c1d c1dVar = zueVar.J;
        if (c1dVar != null) {
            if (zueVar.Y) {
                if (c1dVar.document == null) {
                    org.telegram.ui.ActionBar.e eVar = this.s3;
                    if (eVar != null) {
                        eVar.presentFragment(new uxe(zueVar, null, true));
                        return;
                    }
                    return;
                }
            } else {
                return;
            }
        }
        SharedPreferences.Editor edit = org.telegram.messenger.a.b.getSharedPreferences("themeconfig", 0).edit();
        if (this.q3 != 1 && !zueVar.o()) {
            str = "lastDayTheme";
        } else {
            str = "lastDarkTheme";
        }
        edit.putString(str, zueVar.k());
        edit.commit();
        if (this.q3 == 1) {
            if (zueVar != ave.J) {
                if (ave.I == ave.J) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                ave.J = zueVar;
                if (z2) {
                    ave.l(true);
                }
            } else {
                return;
            }
        } else if (zueVar != ave.B0()) {
            ave.K1(zueVar, false, -1, view);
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
                    B0 = ave.J;
                } else {
                    B0 = ave.B0();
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
        e14.r(zueVar, zueVar.c0);
        if (this.q3 != 1) {
            ave.M1(this.s3);
        }
    }

    public abstract void M1();

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ws7.a2) {
            String str = (String) objArr[0];
            File file = (File) objArr[1];
            zue zueVar = (zue) this.k3.get(str);
            if (zueVar != null) {
                this.k3.remove(str);
                if (this.l3.remove(zueVar) != null) {
                    Utilities.e.b(new w7b(this, zueVar, file, (byte) 15));
                } else {
                    I1(zueVar);
                }
            }
        } else if (i == ws7.b2) {
            this.k3.remove((String) objArr[0]);
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        for (int i = 0; i < 4; i++) {
            ws7.f(i).b(this, ws7.a2);
            ws7.f(i).b(this, ws7.b2);
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        for (int i = 0; i < 4; i++) {
            ws7.f(i).n(this, ws7.a2);
            ws7.f(i).n(this, ws7.b2);
        }
    }

    @Override
    public final void onDraw(Canvas canvas) {
        float M;
        int i;
        super.onDraw(canvas);
        if (this.i3) {
            if (rf6.a0) {
                M = 0.0f;
            } else {
                M = pm.M(20.0f);
            }
            float f = M;
            float measuredHeight = getMeasuredHeight() - 1;
            int measuredWidth = getMeasuredWidth();
            if (rf6.a0) {
                i = pm.M(20.0f);
            } else {
                i = 0;
            }
            canvas.drawLine(f, measuredHeight, measuredWidth - i, getMeasuredHeight() - 1, ave.h0);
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

    public void L1(zue zueVar) {
    }
}
