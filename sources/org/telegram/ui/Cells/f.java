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
public abstract class f extends ce9 implements ut7 {
    public static final byte[] r3 = new byte[1024];
    public boolean g3;
    public final rs h3;
    public final HashMap i3;
    public final HashMap j3;
    public rvb k3;
    public final e l3;
    public final ArrayList m3;
    public final ArrayList n3;
    public final byte o3;
    public int p3;
    public final org.telegram.ui.ActionBar.e q3;

    public f(Context context, org.telegram.ui.ActionBar.e eVar, int i, ArrayList arrayList, ArrayList arrayList2) {
        super(context, null);
        this.i3 = new HashMap();
        this.j3 = new HashMap();
        this.m3 = arrayList2;
        this.n3 = arrayList;
        this.o3 = i;
        this.q3 = eVar;
        if (i == 2) {
            qwb.h(svb.h5, null, this);
        } else {
            qwb.h(svb.d6, null, this);
        }
        setItemAnimator(null);
        setLayoutAnimation(null);
        rs rsVar = new rs((byte) 18);
        this.h3 = rsVar;
        setPadding(0, 0, 0, 0);
        setClipToPadding(false);
        rsVar.i1(0);
        setLayoutManager(rsVar);
        e eVar2 = new e(this, context);
        this.l3 = eVar2;
        setAdapter(eVar2);
        setOnItemClickListener(new qd9() {
            @Override
            public final void d(int i2, View view) {
                rvb rvbVar = ((ThemesHorizontalListCell$InnerThemeView) view).b;
                f fVar = f.this;
                fVar.I1(rvbVar, view);
                int left = view.getLeft();
                int right = view.getRight();
                if (left < 0) {
                    fVar.A0(left - ul.M(8.0f), 0, null);
                } else if (right > fVar.getMeasuredWidth()) {
                    fVar.A0(right - fVar.getMeasuredWidth(), 0, null);
                }
            }
        });
        setOnItemLongClickListener(new sd9() {
            @Override
            public final boolean d(int i2, View view) {
                f.this.J1(((ThemesHorizontalListCell$InnerThemeView) view).b);
                return true;
            }
        });
    }

    public final void G1(rvb rvbVar) {
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            if (childAt instanceof ThemesHorizontalListCell$InnerThemeView) {
                ThemesHorizontalListCell$InnerThemeView themesHorizontalListCell$InnerThemeView = (ThemesHorizontalListCell$InnerThemeView) childAt;
                if (themesHorizontalListCell$InnerThemeView.b == rvbVar && themesHorizontalListCell$InnerThemeView.c()) {
                    themesHorizontalListCell$InnerThemeView.b.V = true;
                    themesHorizontalListCell$InnerThemeView.a();
                }
            }
        }
    }

    public final void H1(int i) {
        rvb C0;
        View view;
        if (i == 0 && (view = (View) getParent()) != null) {
            i = view.getMeasuredWidth();
        }
        if (i != 0) {
            if (this.o3 == 1) {
                C0 = svb.J;
            } else {
                C0 = svb.C0();
            }
            this.k3 = C0;
            ArrayList arrayList = this.n3;
            int indexOf = arrayList.indexOf(C0);
            if (indexOf < 0 && (indexOf = this.m3.indexOf(this.k3) + arrayList.size()) < 0) {
                return;
            }
            this.h3.g1(indexOf, (i - ul.M(76.0f)) / 2);
        }
    }

    public final void I1(rvb rvbVar, View view) {
        String str;
        rvb C0;
        boolean z;
        boolean z2;
        TLRPC.TL_theme tL_theme = rvbVar.G;
        if (tL_theme != null) {
            if (rvbVar.V) {
                if (tL_theme.document == null) {
                    org.telegram.ui.ActionBar.e eVar = this.q3;
                    if (eVar != null) {
                        eVar.presentFragment(new syb(rvbVar, null, true));
                        return;
                    }
                    return;
                }
            } else {
                return;
            }
        }
        SharedPreferences.Editor edit = org.telegram.messenger.a.b.getSharedPreferences("themeconfig", 0).edit();
        if (this.o3 != 1 && !rvbVar.o()) {
            str = "lastDayTheme";
        } else {
            str = "lastDarkTheme";
        }
        edit.putString(str, rvbVar.k());
        edit.commit();
        if (this.o3 == 1) {
            if (rvbVar != svb.J) {
                if (svb.I == svb.J) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                svb.J = rvbVar;
                if (z2) {
                    svb.l(true);
                }
            } else {
                return;
            }
        } else if (rvbVar != svb.C0()) {
            svb.K1(rvbVar, false, -1, view);
        } else {
            return;
        }
        K1();
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            if (childAt instanceof ThemesHorizontalListCell$InnerThemeView) {
                ThemesHorizontalListCell$InnerThemeView themesHorizontalListCell$InnerThemeView = (ThemesHorizontalListCell$InnerThemeView) childAt;
                if (themesHorizontalListCell$InnerThemeView.b0.o3 == 1) {
                    C0 = svb.J;
                } else {
                    C0 = svb.C0();
                }
                RadioButton radioButton = themesHorizontalListCell$InnerThemeView.a;
                if (themesHorizontalListCell$InnerThemeView.b == C0) {
                    z = true;
                } else {
                    z = false;
                }
                radioButton.a(z, true);
            }
        }
        m14.q(rvbVar, rvbVar.Z);
        if (this.o3 != 1) {
            svb.M1(this.q3);
        }
    }

    public abstract void K1();

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == yt7.a2) {
            String str = (String) objArr[0];
            File file = (File) objArr[1];
            rvb rvbVar = (rvb) this.i3.get(str);
            if (rvbVar != null) {
                this.i3.remove(str);
                if (this.j3.remove(rvbVar) != null) {
                    Utilities.e.b(new oyb(this, rvbVar, file, (byte) 1));
                } else {
                    G1(rvbVar);
                }
            }
        } else if (i == yt7.b2) {
            this.i3.remove((String) objArr[0]);
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        for (int i = 0; i < 4; i++) {
            yt7.f(i).b(this, yt7.a2);
            yt7.f(i).b(this, yt7.b2);
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        for (int i = 0; i < 4; i++) {
            yt7.f(i).n(this, yt7.a2);
            yt7.f(i).n(this, yt7.b2);
        }
    }

    @Override
    public final void onDraw(Canvas canvas) {
        float M;
        int i;
        super.onDraw(canvas);
        if (this.g3) {
            if (fg6.a0) {
                M = 0.0f;
            } else {
                M = ul.M(20.0f);
            }
            float f = M;
            float measuredHeight = getMeasuredHeight() - 1;
            int measuredWidth = getMeasuredWidth();
            if (fg6.a0) {
                i = ul.M(20.0f);
            } else {
                i = 0;
            }
            canvas.drawLine(f, measuredHeight, measuredWidth - i, getMeasuredHeight() - 1, svb.j0);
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
        this.g3 = z;
    }

    public void J1(rvb rvbVar) {
    }
}
