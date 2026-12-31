package defpackage;

import android.graphics.Canvas;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.style.ForegroundColorSpan;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.tgnet.TLObject;
public final class yca extends FrameLayout {
    public boolean a;
    public TextView b;
    public TextView c;
    public TextView d;
    public TextView e;
    public wf0 f;
    public wf0 h;
    public nd0 n;
    public boolean r;
    public un s;
    public LinearLayout w;
    public int x;

    public static defpackage.in2 a(int r20, defpackage.ykb r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yca.a(int, ykb):in2");
    }

    public static in2 b(int i, String str) {
        ?? tLObject = new TLObject();
        tLObject.device_model = str;
        tLObject.platform = str;
        tLObject.app_name = str;
        return a(i, tLObject);
    }

    private void setContentAlpha(float f) {
        TextView textView = this.e;
        if (textView != null) {
            textView.setAlpha(f);
        }
        TextView textView2 = this.d;
        if (textView2 != null) {
            textView2.setAlpha(f);
        }
        TextView textView3 = this.b;
        if (textView3 != null) {
            textView3.setAlpha(f);
        }
        TextView textView4 = this.c;
        if (textView4 != null) {
            textView4.setAlpha(f);
        }
        wf0 wf0Var = this.h;
        if (wf0Var != null) {
            wf0Var.setAlpha(f);
        }
        wf0 wf0Var2 = this.f;
        if (wf0Var2 != null) {
            wf0Var2.setAlpha(1.0f - f);
        }
        LinearLayout linearLayout = this.w;
        if (linearLayout != null) {
            linearLayout.setAlpha(f);
        }
    }

    public final void c(TLObject tLObject, boolean z) {
        String str;
        String e1;
        float f;
        TextView textView = this.c;
        TextView textView2 = this.e;
        TextView textView3 = this.d;
        TextView textView4 = this.b;
        int i = this.x;
        nd0 nd0Var = this.n;
        this.r = z;
        wf0 wf0Var = this.h;
        wf0Var.setRoundRadius(pm.M(10.0f));
        if (tLObject instanceof hub) {
            hub hubVar = (hub) tLObject;
            s8d b2 = gg7.w1(i).b2(Long.valueOf(hubVar.bot_id));
            nd0Var.p(b2);
            wf0Var.setRoundRadius(pm.M(21.0f));
            wf0Var.g(b2, nd0Var);
            textView4.setText(iif.r(b2));
            textView3.setText(rf6.M0(2131745083, null));
            if (TLObject.hasFlag(hubVar.flags, 2)) {
                textView2.setText(rf6.a0(null, null, 2131745081, rf6.x(hubVar.date, false)));
            }
        } else if (tLObject instanceof ykb) {
            ykb ykbVar = (ykb) tLObject;
            wf0Var.setImageDrawable(a(42, ykbVar));
            StringBuilder sb = new StringBuilder();
            if (ykbVar.device_model.length() != 0) {
                sb.append(ykbVar.device_model);
            }
            if (sb.length() == 0) {
                if (ykbVar.platform.length() != 0) {
                    sb.append(ykbVar.platform);
                }
                if (ykbVar.system_version.length() != 0) {
                    if (ykbVar.platform.length() != 0) {
                        sb.append(" ");
                    }
                    sb.append(ykbVar.system_version);
                }
            }
            textView4.setText(sb);
            if ((ykbVar.flags & 1) != 0) {
                setTag(Integer.valueOf(ave.C6));
                e1 = rf6.M0(2131747358, null);
            } else {
                setTag(Integer.valueOf(ave.u6));
                e1 = rf6.e1(ykbVar.date_active);
            }
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            if (ykbVar.country.length() != 0) {
                spannableStringBuilder.append((CharSequence) ykbVar.country);
            }
            if (spannableStringBuilder.length() != 0) {
                nr3 nr3Var = new nr3();
                nr3Var.b = pm.M(1.5f);
                nr3Var.c = 7.0f;
                nr3Var.d = 2.0f;
                f = 1.5f;
                spannableStringBuilder.append((CharSequence) " . ").setSpan(nr3Var, spannableStringBuilder.length() - 2, spannableStringBuilder.length() - 1, 0);
            } else {
                f = 1.5f;
            }
            spannableStringBuilder.append((CharSequence) e1);
            textView2.setText(spannableStringBuilder);
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
            spannableStringBuilder2.append((CharSequence) ykbVar.app_name);
            spannableStringBuilder2.append((CharSequence) " ").append((CharSequence) ykbVar.app_version);
            if (ykbVar.sim_bind_primary) {
                nr3 nr3Var2 = new nr3();
                nr3Var2.b = pm.M(f);
                nr3Var2.c = 7.0f;
                nr3Var2.d = 2.0f;
                spannableStringBuilder2.append((CharSequence) " . ").setSpan(nr3Var2, spannableStringBuilder2.length() - 2, spannableStringBuilder2.length() - 1, 0);
                int length = spannableStringBuilder2.length();
                spannableStringBuilder2.append((CharSequence) rf6.M0(2131744828, null));
                spannableStringBuilder2.setSpan(new ForegroundColorSpan(ave.v0(null, ave.h6, false)), length, spannableStringBuilder2.length(), 33);
            }
            textView3.setText(spannableStringBuilder2);
        } else if (tLObject instanceof ncd) {
            ncd ncdVar = (ncd) tLObject;
            s8d b22 = gg7.w1(i).b2(Long.valueOf(ncdVar.bot_id));
            textView4.setText(ncdVar.domain);
            if (b22 != null) {
                nd0Var.p(b22);
                str = iif.k(b22, true);
                wf0Var.g(b22, nd0Var);
            } else {
                str = "";
            }
            int i2 = ave.u6;
            setTag(Integer.valueOf(i2));
            textView.setText(rf6.e1(ncdVar.date_active));
            bwe.X(textView, i2, null);
            StringBuilder sb2 = new StringBuilder();
            if (ncdVar.ip.length() != 0) {
                sb2.append(ncdVar.ip);
            }
            if (ncdVar.region.length() != 0) {
                if (sb2.length() != 0) {
                    sb2.append(" ");
                }
                sb2.append("— ");
                sb2.append(ncdVar.region);
            }
            textView2.setText(sb2);
            StringBuilder sb3 = new StringBuilder();
            if (!TextUtils.isEmpty(str)) {
                sb3.append(str);
            }
            if (ncdVar.browser.length() != 0) {
                if (sb3.length() != 0) {
                    sb3.append(", ");
                }
                sb3.append(ncdVar.browser);
            }
            if (ncdVar.platform.length() != 0) {
                if (sb3.length() != 0) {
                    sb3.append(", ");
                }
                sb3.append(ncdVar.platform);
            }
            textView3.setText(sb3);
        }
    }

    @Override
    public final void onDraw(Canvas canvas) {
        int i;
        int i2 = 0;
        float f = 0.0f;
        setContentAlpha(1.0f - this.s.f(false, 0.0f));
        if (this.r) {
            if (this.a) {
                i = 49;
            } else {
                i = 72;
            }
            if (!rf6.a0) {
                f = pm.M(i);
            }
            float f2 = f;
            float measuredHeight = getMeasuredHeight() - 1;
            int measuredWidth = getMeasuredWidth();
            if (rf6.a0) {
                i2 = pm.M(i);
            }
            canvas.drawLine(f2, measuredHeight, measuredWidth - i2, getMeasuredHeight() - 1, ave.h0);
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        float f;
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824);
        if (!this.a) {
            f = 70.0f;
        } else {
            f = 90.0f;
        }
        super.onMeasure(makeMeasureSpec, View.MeasureSpec.makeMeasureSpec(pm.M(f) + (this.r ? 1 : 0), 1073741824));
    }
}
