package defpackage;

import android.content.Context;
import android.util.Pair;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.io.File;
import org.telegram.messenger.Utilities;
import org.telegram.ui.LaunchActivity;
public final class yq0 extends y21 {
    public final wue a;
    public final wq0 b;
    public final xq0 c;
    public final TextView d;
    public final TextView e;
    public zq0 f;
    public int h;

    public yq0(Context context, wue wueVar) {
        super(context, wueVar);
        this.h = 0;
        this.a = wueVar;
        wq0 wq0Var = new wq0(pm.M(10.0f));
        wq0Var.a.setColor(ave.u0(ave.oj, wueVar));
        this.b = wq0Var;
        setBackground(wq0Var);
        ImageView imageView = new ImageView(context);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        xq0 xq0Var = new xq0(context, imageView);
        this.c = xq0Var;
        imageView.setImageDrawable(xq0Var);
        addView(imageView, g2i.d(40, 40.0f, 23, 7.0f, 0.0f, 0.0f, 0.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        addView(linearLayout, g2i.d(-1, -2.0f, 23, 54.0f, 0.0f, 0.0f, 0.0f));
        TextView textView = new TextView(context);
        this.d = textView;
        textView.setTextSize(1, 14.0f);
        int i = ave.qj;
        bwe.X(textView, i, wueVar);
        textView.setTypeface(pm.o());
        TextView l = dd8.l(linearLayout, textView, g2i.t(-1, -2, 55, 0, 0, 0, 2), context);
        this.e = l;
        l.setTextSize(1, 13.0f);
        bwe.X(l, i, wueVar);
        linearLayout.addView(l, g2i.t(-1, -2, 55, 0, 0, 0, 0));
    }

    private void setButton(int i) {
        if (this.h != i) {
            this.h = i;
            if (i == 0) {
                setButton((x21) null);
                return;
            }
            wue wueVar = this.a;
            if (i == 1) {
                a41 a41Var = new a41(wueVar, getContext(), true);
                a41Var.e(rf6.M0(2131753029, null));
                a41Var.b = new Runnable(this) {
                    public final yq0 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void run() {
                        File file;
                        byte b = r2;
                        yq0 yq0Var = this.b;
                        switch (b) {
                            case 0:
                                c41 bulletin = yq0Var.getBulletin();
                                if (bulletin != null) {
                                    bulletin.j = 2750;
                                    bulletin.i(true);
                                }
                                zq0 zq0Var = yq0Var.f;
                                if (zq0Var != null) {
                                    zq0Var.a();
                                    return;
                                }
                                return;
                            default:
                                c41 bulletin2 = yq0Var.getBulletin();
                                if (bulletin2 != null) {
                                    bulletin2.b();
                                }
                                zq0 zq0Var2 = yq0Var.f;
                                if (zq0Var2 != null && (file = zq0Var2.d) != null && file.exists()) {
                                    File file2 = zq0Var2.d;
                                    pm.w2(file2, file2.getName(), null, LaunchActivity.N1, null, true);
                                    return;
                                }
                                return;
                        }
                    }
                };
                if (getBulletin() != null) {
                    a41Var.d = getBulletin();
                }
                setButton(a41Var);
            } else if (i == 2) {
                a41 a41Var2 = new a41(wueVar, getContext(), true);
                a41Var2.e(rf6.M0(2131753028, null));
                a41Var2.b = new Runnable(this) {
                    public final yq0 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void run() {
                        File file;
                        byte b = r2;
                        yq0 yq0Var = this.b;
                        switch (b) {
                            case 0:
                                c41 bulletin = yq0Var.getBulletin();
                                if (bulletin != null) {
                                    bulletin.j = 2750;
                                    bulletin.i(true);
                                }
                                zq0 zq0Var = yq0Var.f;
                                if (zq0Var != null) {
                                    zq0Var.a();
                                    return;
                                }
                                return;
                            default:
                                c41 bulletin2 = yq0Var.getBulletin();
                                if (bulletin2 != null) {
                                    bulletin2.b();
                                }
                                zq0 zq0Var2 = yq0Var.f;
                                if (zq0Var2 != null && (file = zq0Var2.d) != null && file.exists()) {
                                    File file2 = zq0Var2.d;
                                    pm.w2(file2, file2.getName(), null, LaunchActivity.N1, null, true);
                                    return;
                                }
                                return;
                        }
                    }
                };
                if (getBulletin() != null) {
                    a41Var2.d = getBulletin();
                }
                setButton(a41Var2);
            }
        }
    }

    public final boolean g(zq0 zq0Var) {
        boolean z;
        zq0 zq0Var2 = this.f;
        xq0 xq0Var = this.c;
        if (zq0Var2 != zq0Var) {
            un unVar = xq0Var.k;
            xq0Var.h = false;
            unVar.getClass();
            unVar.f(true, 0.0f);
            a79 a79Var = xq0Var.l;
            if (a79Var != null) {
                a79Var.y(true);
                xq0Var.l = null;
            }
            un unVar2 = xq0Var.i;
            xq0Var.f = false;
            unVar2.getClass();
            unVar2.f(true, 0.0f);
        }
        this.f = zq0Var;
        this.d.setText(zq0Var.c);
        boolean c = zq0Var.c();
        TextView textView = this.e;
        if (c) {
            Pair b = zq0Var.b();
            xq0Var.getClass();
            if (((Long) b.second).longValue() > 0) {
                z = true;
            } else {
                z = false;
            }
            xq0Var.f = z;
            if (z) {
                xq0Var.g = Utilities.i(((float) ((Long) b.first).longValue()) / ((float) ((Long) b.second).longValue()), 1.0f, 0.0f);
            }
            xq0Var.invalidateSelf();
            if (((Long) b.first).longValue() <= 0) {
                textView.setText(rf6.M0(2131753026, null));
            } else {
                int i = (((Long) b.second).longValue() > 0L ? 1 : (((Long) b.second).longValue() == 0L ? 0 : -1));
                Object obj = b.first;
                if (i <= 0) {
                    textView.setText(pm.j0(((Long) obj).longValue(), false, false));
                } else {
                    textView.setText(pm.j0(((Long) obj).longValue(), false, false) + " / " + pm.j0(((Long) b.second).longValue(), false, false));
                }
            }
            setButton(1);
            return false;
        } else if (zq0Var.i) {
            c41 bulletin = getBulletin();
            if (bulletin != null) {
                bulletin.b();
            }
            return true;
        } else {
            if (zq0Var.h) {
                textView.setText(rf6.M0(2131753027, null));
                setButton(2);
                if (!xq0Var.h) {
                    xq0Var.h = true;
                    a79 a79Var2 = new a79(2131623990, pm.M(40.0f), pm.M(40.0f));
                    xq0Var.l = a79Var2;
                    a79Var2.N(xq0Var.a);
                    xq0Var.l.F(true);
                    xq0Var.l.start();
                    xq0Var.g = 1.0f;
                }
                c41 bulletin2 = getBulletin();
                if (bulletin2 != null) {
                    bulletin2.i(false);
                    bulletin2.j = 5000;
                    bulletin2.i(true);
                }
            }
            return false;
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(pm.M(68.0f), 1073741824));
    }

    public void setArrow(int i) {
        boolean z;
        wq0 wq0Var = this.b;
        wq0Var.getClass();
        if (i >= 0) {
            z = true;
        } else {
            z = false;
        }
        wq0Var.e = z;
        if (z) {
            wq0Var.f = i;
        }
        wq0Var.invalidateSelf();
    }

    @Override
    public final void updateColors() {
        super.updateColors();
        wq0 wq0Var = this.b;
        if (wq0Var != null) {
            try {
                wq0Var.a.setColor(ave.u0(ave.oj, this.a));
                wq0Var.invalidateSelf();
            } catch (Exception e) {
                qe4.g(e, true);
            }
        }
    }
}
