package defpackage;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.ui.FiltersSetupActivity;
public final class xp4 extends oa {
    public final Context d;
    public final FiltersSetupActivity e;

    public xp4(FiltersSetupActivity filtersSetupActivity, Context context) {
        this.e = filtersSetupActivity;
        this.d = context;
    }

    @Override
    public final boolean D(pp9 pp9Var) {
        int i = pp9Var.f;
        if (i != 3 && i != 0 && i != 5 && i != 1) {
            return true;
        }
        return false;
    }

    @Override
    public final int b() {
        return this.e.n.size();
    }

    @Override
    public final int d(int i) {
        vp4 vp4Var;
        ArrayList arrayList = this.e.n;
        if (i >= 0 && i < arrayList.size() && (vp4Var = (vp4) arrayList.get(i)) != null) {
            return vp4Var.a;
        }
        return 3;
    }

    @Override
    public final void t(defpackage.pp9 r20, int r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xp4.t(pp9, int):void");
    }

    @Override
    public final pp9 x(ViewGroup viewGroup, int i) {
        tp4 tp4Var;
        int i2;
        int i3;
        int i4;
        int i5;
        Context context = this.d;
        if (i != 0) {
            if (i != 1) {
                int i6 = 5;
                if (i != 2) {
                    if (i != 3) {
                        if (i != 4) {
                            if (i != 6) {
                                ?? frameLayout = new FrameLayout(context);
                                TextView textView = new TextView(context);
                                frameLayout.a = textView;
                                qsd.X(textView, ord.A6, null);
                                g19.x(textView, 1, 16.0f, 1, 1);
                                textView.setSingleLine(true);
                                TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
                                textView.setEllipsize(truncateAt);
                                if (qo6.a0) {
                                    i2 = 5;
                                } else {
                                    i2 = 3;
                                }
                                textView.setGravity(i2);
                                if (qo6.a0) {
                                    i3 = 5;
                                } else {
                                    i3 = 3;
                                }
                                frameLayout.addView(textView, tzg.d(-2, -2.0f, i3, 22.0f, 10.0f, 22.0f, 0.0f));
                                TextView textView2 = new TextView(context);
                                frameLayout.b = textView2;
                                qsd.X(textView2, ord.t6, null);
                                g19.x(textView2, 1, 13.0f, 1, 1);
                                textView2.setSingleLine(true);
                                textView2.setEllipsize(truncateAt);
                                if (qo6.a0) {
                                    i4 = 5;
                                } else {
                                    i4 = 3;
                                }
                                textView2.setGravity(i4);
                                if (qo6.a0) {
                                    i5 = 5;
                                } else {
                                    i5 = 3;
                                }
                                frameLayout.addView(textView2, tzg.d(-2, -2.0f, i5, 22.0f, 35.0f, 22.0f, 0.0f));
                                id9 id9Var = new id9(context);
                                frameLayout.c = id9Var;
                                id9Var.setText(qo6.M0(2131754479, null));
                                qsd.X(id9Var, ord.Bi, null);
                                id9Var.setProgressColor(ord.v0(null, ord.wi, false));
                                int i7 = ord.xi;
                                int v0 = ord.v0(null, i7, false);
                                ord.v0(null, ord.zi, false);
                                id9Var.setBackground(grd.e(v0, 14.0f));
                                Drawable background = id9Var.getBackground();
                                msd M = qsd.M(i7);
                                id9Var.setBackground(background);
                                qsd.j(id9Var, background, M, null, null);
                                frameLayout.addView(id9Var, tzg.i(-2.0f, 28.0f, 8388661, 0.0f, 18.0f, 14.0f, 0.0f));
                                frameLayout.setAddOnClickListener(new qk3(this, frameLayout, (byte) 13));
                                tp4Var = frameLayout;
                            } else {
                                tp4Var = new lod(context);
                            }
                        } else {
                            ?? frameLayout2 = new FrameLayout(context);
                            i5b i5bVar = new i5b(context);
                            frameLayout2.a = i5bVar;
                            i5bVar.setTextSize(16);
                            if (!qo6.a0) {
                                i6 = 3;
                            }
                            i5bVar.setGravity(i6);
                            int i8 = ord.i6;
                            qsd.W(i5bVar, i8, null);
                            i5bVar.setTag(Integer.valueOf(i8));
                            frameLayout2.addView(i5bVar);
                            ImageView imageView = new ImageView(context);
                            frameLayout2.b = imageView;
                            imageView.setScaleType(ImageView.ScaleType.CENTER);
                            frameLayout2.addView(imageView);
                            tp4Var = frameLayout2;
                        }
                    } else {
                        tp4Var = new xod(context);
                    }
                } else {
                    tp4 tp4Var2 = new tp4(this.e, context);
                    tp4Var2.setOnReorderButtonTouchListener(new h8(this, tp4Var2, (byte) 5));
                    tp4Var2.setOnOptionsClick(new pk3(this, (byte) 20));
                    tp4Var = tp4Var2;
                }
            } else {
                SpannableStringBuilder X2 = an.X2(qo6.a0(null, null, 2131751638, new Object[0]));
                ?? frameLayout3 = new FrameLayout(context);
                ?? imageView2 = new ImageView(context);
                frameLayout3.a = imageView2;
                imageView2.f(2131624019, 90, 90, null);
                imageView2.setScaleType(ImageView.ScaleType.CENTER);
                imageView2.d();
                imageView2.setImportantForAccessibility(2);
                frameLayout3.addView(imageView2, tzg.d(90, 90.0f, 49, 0.0f, 14.0f, 0.0f, 0.0f));
                imageView2.setOnClickListener(new pk3(frameLayout3, (byte) 19));
                TextView textView3 = new TextView(context);
                qsd.X(textView3, ord.v6, null);
                textView3.setTextSize(1, 14.0f);
                textView3.setGravity(17);
                textView3.setText(X2);
                frameLayout3.addView(textView3, tzg.d(-1, -2.0f, 49, 40.0f, 121.0f, 40.0f, 24.0f));
                tp4Var = frameLayout3;
            }
        } else {
            tp4Var = new or5(context);
        }
        return new pp9(tp4Var);
    }
}
