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
public abstract class f extends bn9 implements r18 {
    public static final byte[] u3 = new byte[1024];
    public boolean j3;
    public final zs k3;
    public final HashMap l3;
    public final HashMap m3;
    public i6c n3;
    public final e o3;
    public final ArrayList p3;
    public final ArrayList q3;
    public final byte r3;
    public int s3;
    public final org.telegram.ui.ActionBar.e t3;

    public f(Context context, org.telegram.ui.ActionBar.e eVar, int i, ArrayList arrayList, ArrayList arrayList2) {
        super(context, null);
        this.l3 = new HashMap();
        this.m3 = new HashMap();
        this.p3 = arrayList2;
        this.q3 = arrayList;
        this.r3 = i;
        this.t3 = eVar;
        if (i == 2) {
            m7c.h(j6c.b5, null, this);
        } else {
            m7c.h(j6c.X5, null, this);
        }
        setItemAnimator(null);
        setLayoutAnimation(null);
        zs zsVar = new zs((byte) 18);
        this.k3 = zsVar;
        setPadding(0, 0, 0, 0);
        setClipToPadding(false);
        zsVar.i1(0);
        setLayoutManager(zsVar);
        e eVar2 = new e(this, context);
        this.o3 = eVar2;
        setAdapter(eVar2);
        setOnItemClickListener(new pm9() {
            @Override
            public final void d(int i2, View view) {
                i6c i6cVar = ((ThemesHorizontalListCell$InnerThemeView) view).b;
                f fVar = f.this;
                fVar.I1(i6cVar, view);
                int left = view.getLeft();
                int right = view.getRight();
                if (left < 0) {
                    fVar.C0(left - cm.M(8.0f), 0, null);
                } else if (right > fVar.getMeasuredWidth()) {
                    fVar.C0(right - fVar.getMeasuredWidth(), 0, null);
                }
            }
        });
        setOnItemLongClickListener(new rm9() {
            @Override
            public final boolean d(int i2, View view) {
                f.this.J1(((ThemesHorizontalListCell$InnerThemeView) view).b);
                return true;
            }
        });
    }

    public final void G1(i6c i6cVar) {
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            if (childAt instanceof ThemesHorizontalListCell$InnerThemeView) {
                ThemesHorizontalListCell$InnerThemeView themesHorizontalListCell$InnerThemeView = (ThemesHorizontalListCell$InnerThemeView) childAt;
                if (themesHorizontalListCell$InnerThemeView.b == i6cVar && themesHorizontalListCell$InnerThemeView.c()) {
                    themesHorizontalListCell$InnerThemeView.b.Y = true;
                    themesHorizontalListCell$InnerThemeView.a();
                }
            }
        }
    }

    public final void H1(int i) {
        i6c A0;
        View view;
        if (i == 0 && (view = (View) getParent()) != null) {
            i = view.getMeasuredWidth();
        }
        if (i != 0) {
            if (this.r3 == 1) {
                A0 = j6c.J;
            } else {
                A0 = j6c.A0();
            }
            this.n3 = A0;
            ArrayList arrayList = this.q3;
            int indexOf = arrayList.indexOf(A0);
            if (indexOf < 0 && (indexOf = this.p3.indexOf(this.n3) + arrayList.size()) < 0) {
                return;
            }
            this.k3.g1(indexOf, (i - cm.M(76.0f)) / 2);
        }
    }

    public final void I1(i6c i6cVar, View view) {
        String str;
        i6c A0;
        boolean z;
        boolean z2;
        TLRPC.TL_theme tL_theme = i6cVar.J;
        if (tL_theme != null) {
            if (i6cVar.Y) {
                if (tL_theme.document == null) {
                    org.telegram.ui.ActionBar.e eVar = this.t3;
                    if (eVar != null) {
                        eVar.presentFragment(new o9c(i6cVar, null, true));
                        return;
                    }
                    return;
                }
            } else {
                return;
            }
        }
        SharedPreferences.Editor edit = org.telegram.messenger.a.b.getSharedPreferences("themeconfig", 0).edit();
        if (this.r3 != 1 && !i6cVar.o()) {
            str = "lastDayTheme";
        } else {
            str = "lastDarkTheme";
        }
        edit.putString(str, i6cVar.k());
        edit.commit();
        if (this.r3 == 1) {
            if (i6cVar != j6c.J) {
                if (j6c.I == j6c.J) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                j6c.J = i6cVar;
                if (z2) {
                    j6c.l(true);
                }
            } else {
                return;
            }
        } else if (i6cVar != j6c.A0()) {
            j6c.J1(i6cVar, false, -1, view);
        } else {
            return;
        }
        K1();
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            if (childAt instanceof ThemesHorizontalListCell$InnerThemeView) {
                ThemesHorizontalListCell$InnerThemeView themesHorizontalListCell$InnerThemeView = (ThemesHorizontalListCell$InnerThemeView) childAt;
                if (themesHorizontalListCell$InnerThemeView.e0.r3 == 1) {
                    A0 = j6c.J;
                } else {
                    A0 = j6c.A0();
                }
                RadioButton radioButton = themesHorizontalListCell$InnerThemeView.a;
                if (themesHorizontalListCell$InnerThemeView.b == A0) {
                    z = true;
                } else {
                    z = false;
                }
                radioButton.a(z, true);
            }
        }
        a54.q(i6cVar, i6cVar.c0);
        if (this.r3 != 1) {
            j6c.L1(this.t3);
        }
    }

    public abstract void K1();

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == v18.a2) {
            String str = (String) objArr[0];
            File file = (File) objArr[1];
            i6c i6cVar = (i6c) this.l3.get(str);
            if (i6cVar != null) {
                this.l3.remove(str);
                if (this.m3.remove(i6cVar) != null) {
                    Utilities.e.b(new hsb(this, i6cVar, file, (byte) 7));
                } else {
                    G1(i6cVar);
                }
            }
        } else if (i == v18.b2) {
            this.l3.remove((String) objArr[0]);
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        for (int i = 0; i < 4; i++) {
            v18.f(i).b(this, v18.a2);
            v18.f(i).b(this, v18.b2);
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        for (int i = 0; i < 4; i++) {
            v18.f(i).n(this, v18.a2);
            v18.f(i).n(this, v18.b2);
        }
    }

    @Override
    public final void onDraw(Canvas canvas) {
        float M;
        int i;
        super.onDraw(canvas);
        if (this.j3) {
            if (on6.a0) {
                M = 0.0f;
            } else {
                M = cm.M(20.0f);
            }
            float f = M;
            float measuredHeight = getMeasuredHeight() - 1;
            int measuredWidth = getMeasuredWidth();
            if (on6.a0) {
                i = cm.M(20.0f);
            } else {
                i = 0;
            }
            canvas.drawLine(f, measuredHeight, measuredWidth - i, getMeasuredHeight() - 1, j6c.h0);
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
        this.j3 = z;
    }

    public void J1(i6c i6cVar) {
    }
}
