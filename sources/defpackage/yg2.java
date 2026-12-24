package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Path;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.HashSet;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.e;
public final class yg2 {
    public final c8 a;
    public final c8 b;
    public final c8 c;
    public final c8 d;
    public final c8 e;
    public final wg2 f;
    public final int g;
    public o8 h;
    public final xg2 i;
    public long j;
    public int k;
    public int l;
    public final FrameLayout m;
    public final TextView n;
    public boolean o;

    public yg2(Context context, int i, h09 h09Var, boolean z, final xg2 xg2Var, h8c h8cVar) {
        int i2;
        this.g = i;
        this.i = xg2Var;
        if (z) {
            i2 = 2131232595;
        } else {
            i2 = 0;
        }
        ?? actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(i2, 0, h8cVar, context);
        actionBarPopupWindow$ActionBarPopupWindowLayout.a0 = new Path();
        this.f = actionBarPopupWindow$ActionBarPopupWindowLayout;
        actionBarPopupWindow$ActionBarPopupWindowLayout.setFitItems(true);
        if (h09Var != null) {
            c8 c = t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, 2131232072, xo6.M0(2131753710, null), false, h8cVar);
            this.a = c;
            c.setOnClickListener(new r90(h09Var, (byte) 1));
        }
        c8 c2 = t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, 2131232418, xo6.M0(2131744799, null), false, h8cVar);
        this.b = c2;
        c2.setOnClickListener(new View.OnClickListener(this) {
            public final yg2 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r3;
                xg2 xg2Var2 = xg2Var;
                yg2 yg2Var = this.b;
                switch (b) {
                    case 0:
                        yg2Var.a();
                        xg2Var2.w();
                        return;
                    case 1:
                        yg2Var.a();
                        xg2Var2.x(yg2Var.l);
                        return;
                    case 2:
                        yg2Var.a();
                        xg2Var2.x(yg2Var.k);
                        return;
                    case 3:
                        yg2Var.a();
                        xg2Var2.r();
                        return;
                    case 4:
                        yg2Var.a();
                        cn.g3(new mg2(xg2Var2, (byte) 1));
                        return;
                    default:
                        xg2Var2.a();
                        yg2Var.a();
                        return;
                }
            }
        });
        c8 c3 = t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, 2131232272, xo6.M0(2131747942, null), false, h8cVar);
        this.d = c3;
        c3.setOnClickListener(new View.OnClickListener(this) {
            public final yg2 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r3;
                xg2 xg2Var2 = xg2Var;
                yg2 yg2Var = this.b;
                switch (b) {
                    case 0:
                        yg2Var.a();
                        xg2Var2.w();
                        return;
                    case 1:
                        yg2Var.a();
                        xg2Var2.x(yg2Var.l);
                        return;
                    case 2:
                        yg2Var.a();
                        xg2Var2.x(yg2Var.k);
                        return;
                    case 3:
                        yg2Var.a();
                        xg2Var2.r();
                        return;
                    case 4:
                        yg2Var.a();
                        cn.g3(new mg2(xg2Var2, (byte) 1));
                        return;
                    default:
                        xg2Var2.a();
                        yg2Var.a();
                        return;
                }
            }
        });
        c8 c4 = t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, 2131232272, xo6.M0(2131747942, null), false, h8cVar);
        this.e = c4;
        c4.setOnClickListener(new View.OnClickListener(this) {
            public final yg2 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r3;
                xg2 xg2Var2 = xg2Var;
                yg2 yg2Var = this.b;
                switch (b) {
                    case 0:
                        yg2Var.a();
                        xg2Var2.w();
                        return;
                    case 1:
                        yg2Var.a();
                        xg2Var2.x(yg2Var.l);
                        return;
                    case 2:
                        yg2Var.a();
                        xg2Var2.x(yg2Var.k);
                        return;
                    case 3:
                        yg2Var.a();
                        xg2Var2.r();
                        return;
                    case 4:
                        yg2Var.a();
                        cn.g3(new mg2(xg2Var2, (byte) 1));
                        return;
                    default:
                        xg2Var2.a();
                        yg2Var.a();
                        return;
                }
            }
        });
        t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, 2131232273, xo6.M0(2131747939, null), false, h8cVar).setOnClickListener(new vg2(this, context, h8cVar, i, xg2Var, (byte) 0));
        t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, 2131232121, xo6.M0(2131747479, null), false, h8cVar).setOnClickListener(new View.OnClickListener(this) {
            public final yg2 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r3;
                xg2 xg2Var2 = xg2Var;
                yg2 yg2Var = this.b;
                switch (b) {
                    case 0:
                        yg2Var.a();
                        xg2Var2.w();
                        return;
                    case 1:
                        yg2Var.a();
                        xg2Var2.x(yg2Var.l);
                        return;
                    case 2:
                        yg2Var.a();
                        xg2Var2.x(yg2Var.k);
                        return;
                    case 3:
                        yg2Var.a();
                        xg2Var2.r();
                        return;
                    case 4:
                        yg2Var.a();
                        cn.g3(new mg2(xg2Var2, (byte) 1));
                        return;
                    default:
                        xg2Var2.a();
                        yg2Var.a();
                        return;
                }
            }
        });
        c8 c5 = t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, 0, "", false, h8cVar);
        this.c = c5;
        c5.setOnClickListener(new View.OnClickListener(this) {
            public final yg2 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r3;
                xg2 xg2Var2 = xg2Var;
                yg2 yg2Var = this.b;
                switch (b) {
                    case 0:
                        yg2Var.a();
                        xg2Var2.w();
                        return;
                    case 1:
                        yg2Var.a();
                        xg2Var2.x(yg2Var.l);
                        return;
                    case 2:
                        yg2Var.a();
                        xg2Var2.x(yg2Var.k);
                        return;
                    case 3:
                        yg2Var.a();
                        xg2Var2.r();
                        return;
                    case 4:
                        yg2Var.a();
                        cn.g3(new mg2(xg2Var2, (byte) 1));
                        return;
                    default:
                        xg2Var2.a();
                        yg2Var.a();
                        return;
                }
            }
        });
        FrameLayout frameLayout = new FrameLayout(context);
        this.m = frameLayout;
        n9c.h(l8c.B8, h8cVar, frameLayout);
        actionBarPopupWindow$ActionBarPopupWindowLayout.a(frameLayout, mgf.o(-1, 8));
        TextView textView = new TextView(context);
        this.n = textView;
        textView.setPadding(cn.M(13.0f), cn.M(8.0f), cn.M(13.0f), cn.M(8.0f));
        textView.setTextSize(1, 13.0f);
        n9c.X(textView, l8c.y8, h8cVar);
        frameLayout.setTag(2131296439, 1);
        textView.setTag(2131296439, 1);
        actionBarPopupWindow$ActionBarPopupWindowLayout.a(textView, mgf.o(-2, -2));
        int i3 = l8c.C5;
        l4a W = l8c.W(l8c.u0(i3, h8cVar), 0, 6);
        j9c M = n9c.M(i3);
        textView.setBackground(W);
        n9c.j(textView, W, null, M, h8cVar);
        textView.setOnClickListener(new View.OnClickListener(this) {
            public final yg2 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r3;
                xg2 xg2Var2 = xg2Var;
                yg2 yg2Var = this.b;
                switch (b) {
                    case 0:
                        yg2Var.a();
                        xg2Var2.w();
                        return;
                    case 1:
                        yg2Var.a();
                        xg2Var2.x(yg2Var.l);
                        return;
                    case 2:
                        yg2Var.a();
                        xg2Var2.x(yg2Var.k);
                        return;
                    case 3:
                        yg2Var.a();
                        xg2Var2.r();
                        return;
                    case 4:
                        yg2Var.a();
                        cn.g3(new mg2(xg2Var2, (byte) 1));
                        return;
                    default:
                        xg2Var2.a();
                        yg2Var.a();
                        return;
                }
            }
        });
    }

    public static String b(int i) {
        StringBuilder sb = new StringBuilder();
        int i2 = i / 86400;
        int i3 = i - (86400 * i2);
        int i4 = i3 / 3600;
        int i5 = (i3 - (i4 * 3600)) / 60;
        if (i2 != 0) {
            sb.append(i2);
            sb.append(xo6.M0(2131745251, null));
        }
        if (i4 != 0) {
            if (sb.length() > 0) {
                sb.append(" ");
            }
            sb.append(i4);
            sb.append(xo6.M0(2131745250, null));
        }
        if (i5 != 0) {
            if (sb.length() > 0) {
                sb.append(" ");
            }
            sb.append(i5);
            sb.append(xo6.M0(2131745249, null));
        }
        return xo6.a0("MuteForButton", null, 2131747940, sb.toString());
    }

    public static void c(c8 c8Var, int i) {
        int v0 = l8c.v0(null, i, false);
        c8Var.c(i, i);
        c8Var.i(0.1f, i);
        if (c8Var.getTextView() != null && c8Var.getTextView().getCurrentTextColor() == v0) {
            return;
        }
        c8Var.d(v0, v0);
        c8Var.setSelectorColor(l8c.q1(0.1f, v0));
    }

    public final void a() {
        o8 o8Var = this.h;
        if (o8Var != null) {
            o8Var.d(true);
            this.h.d(true);
        }
        this.i.dismiss();
        this.j = System.currentTimeMillis();
    }

    public final void d(e eVar, View view, float f, float f2, boolean z) {
        float measuredWidth;
        float measuredHeight;
        if (eVar.getFragmentView() != null) {
            wg2 wg2Var = this.f;
            o8 o8Var = new o8(wg2Var, -2, -2);
            this.h = o8Var;
            o8Var.e = true;
            o8Var.c = (short) 220;
            o8Var.setOutsideTouchable(true);
            this.h.setClippingEnabled(true);
            this.h.setAnimationStyle(2131755192);
            this.h.setFocusable(true);
            wg2Var.measure(View.MeasureSpec.makeMeasureSpec(cn.M(1000.0f), Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(cn.M(1000.0f), Integer.MIN_VALUE));
            this.h.setInputMethodMode(2);
            this.h.getContentView().setFocusableInTouchMode(true);
            while (view != eVar.getFragmentView()) {
                if (view.getParent() == null) {
                    return;
                }
                f += view.getX();
                f2 += view.getY();
                view = (View) view.getParent();
            }
            if (z) {
                measuredWidth = f - cn.O(8.0f);
                measuredHeight = cn.O(16.0f);
            } else {
                measuredWidth = f - (wg2Var.getMeasuredWidth() / 2.0f);
                measuredHeight = wg2Var.getMeasuredHeight() / 2.0f;
            }
            this.h.showAtLocation(eVar.getFragmentView(), 0, (int) measuredWidth, (int) (f2 - measuredHeight));
            this.h.b();
        }
    }

    public final void e(long j, long j2, HashSet hashSet) {
        int i;
        int i2;
        int i3;
        if (System.currentTimeMillis() - this.j < 200) {
            cn.g3(new g60(this, j, j2, hashSet, (byte) 1));
            return;
        }
        int i4 = this.g;
        boolean s2 = pq7.v1(i4).s2(j, j2, null);
        c8 c8Var = this.c;
        c8 c8Var2 = this.b;
        if (s2) {
            c8Var.k(xo6.M0(2131743294, null), 2131232427, null);
            i = l8c.r6;
            c8Var2.setVisibility(8);
        } else {
            c8Var.k(xo6.M0(2131747937, null), 2131232271, null);
            int i5 = l8c.k7;
            c8Var2.setVisibility(0);
            if (pq7.v1(i4).t2(j, j2)) {
                c8Var2.k(xo6.M0(2131744801, null), 2131232417, null);
            } else {
                c8Var2.k(xo6.M0(2131744799, null), 2131232418, null);
            }
            i = i5;
        }
        if (this.o) {
            this.a.setVisibility(8);
        }
        if (!s2 && !this.o) {
            SharedPreferences sharedPreferences = pq7.v1(i4).c4;
            i3 = sharedPreferences.getInt("last_selected_mute_until_time", 0);
            i2 = sharedPreferences.getInt("last_selected_mute_until_time2", 0);
        } else {
            i2 = 0;
            i3 = 0;
        }
        c8 c8Var3 = this.d;
        if (i3 != 0) {
            this.l = i3;
            c8Var3.setVisibility(0);
            c8Var3.getImageView().setImageDrawable(rdc.a(i3));
            c8Var3.setText(b(i3));
        } else {
            c8Var3.setVisibility(8);
        }
        c8 c8Var4 = this.e;
        if (i2 != 0) {
            this.k = i2;
            c8Var4.setVisibility(0);
            c8Var4.getImageView().setImageDrawable(rdc.a(i2));
            c8Var4.setText(b(i2));
        } else {
            c8Var4.setVisibility(8);
        }
        c(c8Var, i);
        FrameLayout frameLayout = this.m;
        TextView textView = this.n;
        if (hashSet != null && !hashSet.isEmpty()) {
            frameLayout.setVisibility(0);
            textView.setVisibility(0);
            textView.setText(cn.R2(xo6.G(hashSet.size(), "TopicNotificationsExceptions", new Object[0]), l8c.h6, 1, null, null));
            return;
        }
        frameLayout.setVisibility(8);
        textView.setVisibility(8);
    }
}
