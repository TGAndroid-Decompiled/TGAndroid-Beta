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
public abstract class f extends l99 implements ap7 {
    public static final byte[] q3 = new byte[1024];
    public boolean f3;
    public final zr g3;
    public final HashMap h3;
    public final HashMap i3;
    public oqb j3;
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
            nrb.h(pqb.h5, null, this);
        } else {
            nrb.h(pqb.d6, null, this);
        }
        setItemAnimator(null);
        setLayoutAnimation(null);
        zr zrVar = new zr((byte) 18);
        this.g3 = zrVar;
        setPadding(0, 0, 0, 0);
        setClipToPadding(false);
        zrVar.i1(0);
        setLayoutManager(zrVar);
        e eVar2 = new e(this, context);
        this.k3 = eVar2;
        setAdapter(eVar2);
        setOnItemClickListener(new z89() {
            @Override
            public final void e(int i2, View view) {
                oqb oqbVar = ((ThemesHorizontalListCell$InnerThemeView) view).b;
                f fVar = f.this;
                fVar.E1(oqbVar, view);
                int left = view.getLeft();
                int right = view.getRight();
                if (left < 0) {
                    fVar.z0(left - gl.M(8.0f), 0, null);
                } else if (right > fVar.getMeasuredWidth()) {
                    fVar.z0(right - fVar.getMeasuredWidth(), 0, null);
                }
            }
        });
        setOnItemLongClickListener(new b99() {
            @Override
            public final boolean e(int i2, View view) {
                f.this.F1(((ThemesHorizontalListCell$InnerThemeView) view).b);
                return true;
            }
        });
    }

    public final void C1(oqb oqbVar) {
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            if (childAt instanceof ThemesHorizontalListCell$InnerThemeView) {
                ThemesHorizontalListCell$InnerThemeView themesHorizontalListCell$InnerThemeView = (ThemesHorizontalListCell$InnerThemeView) childAt;
                if (themesHorizontalListCell$InnerThemeView.b == oqbVar && themesHorizontalListCell$InnerThemeView.c()) {
                    themesHorizontalListCell$InnerThemeView.b.V = true;
                    themesHorizontalListCell$InnerThemeView.a();
                }
            }
        }
    }

    public final void D1(int i) {
        oqb B0;
        View view;
        if (i == 0 && (view = (View) getParent()) != null) {
            i = view.getMeasuredWidth();
        }
        if (i != 0) {
            if (this.n3 == 1) {
                B0 = pqb.J;
            } else {
                B0 = pqb.B0();
            }
            this.j3 = B0;
            ArrayList arrayList = this.m3;
            int indexOf = arrayList.indexOf(B0);
            if (indexOf < 0 && (indexOf = this.l3.indexOf(this.j3) + arrayList.size()) < 0) {
                return;
            }
            this.g3.g1(indexOf, (i - gl.M(76.0f)) / 2);
        }
    }

    public final void E1(oqb oqbVar, View view) {
        String str;
        oqb B0;
        boolean z;
        boolean z2;
        TLRPC.TL_theme tL_theme = oqbVar.G;
        if (tL_theme != null) {
            if (oqbVar.V) {
                if (tL_theme.document == null) {
                    org.telegram.ui.ActionBar.e eVar = this.p3;
                    if (eVar != null) {
                        eVar.presentFragment(new ntb(oqbVar, null, true));
                        return;
                    }
                    return;
                }
            } else {
                return;
            }
        }
        SharedPreferences.Editor edit = org.telegram.messenger.a.b.getSharedPreferences("themeconfig", 0).edit();
        if (this.n3 != 1 && !oqbVar.o()) {
            str = "lastDayTheme";
        } else {
            str = "lastDarkTheme";
        }
        edit.putString(str, oqbVar.k());
        edit.commit();
        if (this.n3 == 1) {
            if (oqbVar != pqb.J) {
                if (pqb.I == pqb.J) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                pqb.J = oqbVar;
                if (z2) {
                    pqb.l(true);
                }
            } else {
                return;
            }
        } else if (oqbVar != pqb.B0()) {
            pqb.I1(oqbVar, false, -1, view);
        } else {
            return;
        }
        G1();
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            if (childAt instanceof ThemesHorizontalListCell$InnerThemeView) {
                ThemesHorizontalListCell$InnerThemeView themesHorizontalListCell$InnerThemeView = (ThemesHorizontalListCell$InnerThemeView) childAt;
                if (themesHorizontalListCell$InnerThemeView.b0.n3 == 1) {
                    B0 = pqb.J;
                } else {
                    B0 = pqb.B0();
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
        nz3.q(oqbVar, oqbVar.Z);
        if (this.n3 != 1) {
            pqb.K1(this.p3);
        }
    }

    public abstract void G1();

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ep7.Y1) {
            String str = (String) objArr[0];
            File file = (File) objArr[1];
            oqb oqbVar = (oqb) this.h3.get(str);
            if (oqbVar != null) {
                this.h3.remove(str);
                if (this.i3.remove(oqbVar) != null) {
                    Utilities.e.c(new dva(this, oqbVar, file, (byte) 29));
                } else {
                    C1(oqbVar);
                }
            }
        } else if (i == ep7.Z1) {
            this.h3.remove((String) objArr[0]);
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        for (int i = 0; i < 4; i++) {
            ep7.f(i).b(this, ep7.Y1);
            ep7.f(i).b(this, ep7.Z1);
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        for (int i = 0; i < 4; i++) {
            ep7.f(i).n(this, ep7.Y1);
            ep7.f(i).n(this, ep7.Z1);
        }
    }

    @Override
    public final void onDraw(Canvas canvas) {
        float M;
        int i;
        super.onDraw(canvas);
        if (this.f3) {
            if (sc6.a0) {
                M = 0.0f;
            } else {
                M = gl.M(20.0f);
            }
            float f = M;
            float measuredHeight = getMeasuredHeight() - 1;
            int measuredWidth = getMeasuredWidth();
            if (sc6.a0) {
                i = gl.M(20.0f);
            } else {
                i = 0;
            }
            canvas.drawLine(f, measuredHeight, measuredWidth - i, getMeasuredHeight() - 1, pqb.j0);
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
        k1();
    }

    public void setDrawDivider(boolean z) {
        this.f3 = z;
    }

    public void F1(oqb oqbVar) {
    }
}
