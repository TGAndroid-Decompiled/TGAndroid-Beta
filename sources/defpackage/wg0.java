package defpackage;

import android.content.Context;
import android.content.Intent;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.HandlerThread;
import android.text.TextPaint;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebView;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import java.io.Serializable;
import java.util.ArrayList;
import org.json.JSONException;
import org.json.JSONObject;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.a;
import org.telegram.messenger.camera.CameraView;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.BubbleActivity;
import org.telegram.ui.Components.Switch;
import org.telegram.ui.LaunchActivity;
public final class wg0 implements b06, ga5, we, hg4, yg6, iyc, eyc, ko9, x78, and, yf8, yn0, jo9, r3b, q3b, k6b, gwb, yn9, CameraView.CameraViewDelegate {
    public final byte a;
    public final Object b;

    public wg0(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final rqd A1(View view, rqd rqdVar) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 14:
                b36 J0 = cn.J0(rqdVar, false);
                ou0 ou0Var = ((nu0) obj).d;
                int i = J0.a;
                int i2 = J0.b;
                int i3 = J0.c;
                int i4 = J0.d;
                Rect rect = ou0Var.x;
                if (rect.left != i || rect.top != i2 || rect.right != i3 || rect.bottom != i4) {
                    rect.set(i, i2, i3, i4);
                    FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) ou0Var.n.getLayoutParams();
                    layoutParams.bottomMargin = rect.bottom;
                    layoutParams.leftMargin = rect.left;
                    layoutParams.rightMargin = rect.right;
                    ou0Var.requestLayout();
                    ou0Var.i();
                }
                return rqd.b;
            case 18:
                d11 d11Var = (d11) obj;
                d11Var.s = rqdVar.a.f(2).d;
                d11Var.invalidate();
                return rqd.b;
            default:
                b36 J02 = cn.J0(rqdVar, false);
                o41 o41Var = ((p41) obj).a;
                if (o41Var != null) {
                    o41Var.setPadding(J02.a, J02.b, J02.c, J02.d);
                }
                view.requestLayout();
                return rqd.b;
        }
    }

    @Override
    public final boolean G(View view) {
        return false;
    }

    @Override
    public final void a(WebView webView, tz tzVar, Uri uri, boolean z, f86 f86Var) {
        String uri2;
        hy0 hy0Var = (hy0) this.b;
        my0 my0Var = hy0Var.U;
        if (webView == hy0Var && my0Var != null) {
            if (webView == my0Var.a && !tzVar.b) {
                if (uri == null) {
                    uri2 = null;
                } else {
                    uri2 = uri.toString();
                }
                String i = my0.i(uri2);
                if (my0Var.x0 && (TextUtils.isEmpty(my0Var.K0) || !TextUtils.equals(my0Var.K0, i) || !TextUtils.equals(my0Var.K0, my0Var.getOriginHost()))) {
                    my0Var.e("onBotWebMessage ignored: untrusted origin");
                    return;
                }
                jy0 d = my0Var.d();
                try {
                    tzVar.a(0);
                    String str = (String) tzVar.c;
                    if (str != null && str.length() <= 1048576) {
                        JSONObject jSONObject = new JSONObject(str);
                        String string = jSONObject.getString("eventType");
                        if (!string.isEmpty() && string.length() <= 128) {
                            cn.g3(new fo7(my0Var, webView, d, string, jSONObject.optString("eventData", null), (byte) 7));
                            return;
                        } else {
                            my0Var.e("onBotWebMessage ignored: invalid event type");
                            return;
                        }
                    }
                    my0Var.e("onBotWebMessage ignored: invalid payload length");
                    return;
                } catch (JSONException e) {
                    tk4.g(e, true);
                    return;
                }
            }
            my0Var.e("onBotWebMessage ignored: invalid source or payload");
        }
    }

    @Override
    public final void b(ag8 ag8Var) {
        BubbleActivity bubbleActivity = (BubbleActivity) this.b;
        BubbleActivity bubbleActivity2 = BubbleActivity.e0;
        yxa.A = false;
        Intent intent = bubbleActivity.Y;
        if (intent != null) {
            bubbleActivity.z(intent, bubbleActivity.Z, bubbleActivity.b0, true, bubbleActivity.a0);
            bubbleActivity.Y = null;
        }
        bubbleActivity.W.e0();
        j38.e().k(j38.q0, ag8Var);
    }

    @Override
    public final void c(Canvas canvas, RectF rectF, RecyclerView recyclerView) {
        uo9 uo9Var = (uo9) recyclerView;
        vn0.a(uo9Var, canvas, rectF, uo9Var, (s3b) this.b);
    }

    @Override
    public final boolean d(int i, View view) {
        cza czaVar = ((du0) this.b).J;
        if (!czaVar.L.r1 && (view instanceof d2b)) {
            fi7 messageObject = ((d2b) view).getMessageObject();
            if (czaVar.c(messageObject)) {
                czaVar.g(messageObject);
                return true;
            }
            czaVar.e(messageObject);
            return true;
        }
        return false;
    }

    @Override
    public final void e() {
        ((ka5) this.b).g();
    }

    @Override
    public final void f(float f, float f2, int i, View view) {
        g91 g91Var = (g91) this.b;
        ArrayList arrayList = g91Var.c;
        if (((f91) arrayList.get(i)).a == 1) {
            Bundle bundle = new Bundle();
            bundle.putBoolean("onlySelect", true);
            bundle.putBoolean("checkCanWrite", false);
            int i2 = g91Var.e;
            if (i2 == 1) {
                bundle.putInt("dialogsType", 6);
            } else if (i2 == 2) {
                bundle.putInt("dialogsType", 5);
            } else {
                bundle.putInt("dialogsType", 4);
            }
            bundle.putBoolean("allowGlobalSearch", false);
            gq3 gq3Var = new gq3(bundle);
            gq3Var.H2 = new g31(g91Var, gq3Var, (byte) 3);
            g91Var.presentFragment(gq3Var);
        } else if (((f91) arrayList.get(i)).a == 2) {
            x81 x81Var = ((f91) arrayList.get(i)).c;
            pa6 pa6Var = new pa6(g91Var, view.getContext());
            pa6Var.h(false);
            pa6Var.setParentWindow(el.N(g91Var, pa6Var, view, f, f2));
            pa6Var.setCallback(new d91(g91Var, x81Var, (byte) 1));
        } else if (((f91) arrayList.get(i)).a == 4) {
            ef efVar = el.L(g91Var.getParentActivity(), xo6.M0(2131747475, null), xo6.M0(2131747476, null), xo6.M0(2131751521, null), new qu0(g91Var, (byte) 15), null).a;
            efVar.show();
            efVar.i();
        }
    }

    @Override
    public final float g(RecyclerView recyclerView) {
        return s3b.j(recyclerView);
    }

    @Override
    public final RecyclerView h(View view) {
        return ((o91) this.b).a(view);
    }

    @Override
    public final Object i(Integer num, Object obj) {
        cza czaVar = (cza) this.b;
        Integer num2 = (Integer) obj;
        if (num.intValue() == -1) {
            new gu0(czaVar.a, xo6.M0(2131746254, null), new hj2(czaVar, (byte) 7)).show();
            return Boolean.TRUE;
        }
        return Boolean.FALSE;
    }

    @Override
    public final void j(int i) {
        yxa.q().edit().putInt("cache_limit", ((Integer) ((ArrayList) this.b).get(i)).intValue()).apply();
    }

    @Override
    public final void k(Canvas canvas, RectF rectF, float f) {
        ob1 ob1Var = (ob1) ((fxd) this.b).b;
        Paint paint = ob1Var.x;
        TextPaint textPaint = ob1Var.e;
        paint.setAlpha((int) (80.0f * f));
        float V1 = cn.V1(0.0f, Math.min(rectF.width(), rectF.height()) / 2.0f, f);
        canvas.drawRoundRect(rectF, V1, V1, paint);
        float i = Utilities.i((f - 0.5f) / 0.5f, 1.0f, 0.0f);
        if (i > 0.0f) {
            int alpha = textPaint.getAlpha();
            textPaint.setAlpha((int) (alpha * i));
            canvas.save();
            float min = Math.min(2.0f, Math.min(rectF.height(), rectF.width()) / cn.M(44.0f));
            canvas.scale(min, min, rectF.centerX(), rectF.centerY());
            canvas.drawText(Integer.toString(ob1Var.l0 + 1), rectF.centerX(), rectF.centerY() + cn.M(5.0f), textPaint);
            canvas.restore();
            textPaint.setAlpha(alpha);
        }
    }

    @Override
    public final void l(int i) {
        boolean z;
        zi0 zi0Var = (zi0) this.b;
        ka5 ka5Var = zi0Var.a;
        z95 z95Var = zi0Var.h;
        if (Build.VERSION.SDK_INT >= 31 && z95Var != null) {
            if (zi0Var.m || ka5.f().a) {
                if (the.a(i, 4) || the.a(i, 2)) {
                    ua5 e = ka5Var.e();
                    ViewGroup viewGroup = zi0Var.o;
                    if (viewGroup != null) {
                        e.b(viewGroup.getY(), zi0Var.n.getWidth(), zi0Var.o.getY() + zi0Var.o.getHeight());
                    }
                    z95Var.g(e);
                }
                z95Var.c = zi0Var.p;
                z95Var.d = zi0Var.n;
                if (ka5Var.j > 0) {
                    z = true;
                } else {
                    z = false;
                }
                z95Var.f(!z);
                int i2 = ka5Var.k;
                int i3 = ka5Var.l;
                z95Var.t = i2;
                z95Var.u = i3;
                z95Var.h();
                z95Var.e();
                Runnable runnable = zi0Var.k;
                if (runnable != null) {
                    runnable.run();
                }
            }
        }
    }

    @Override
    public final void m(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        byte b = this.a;
        Object obj3 = this.b;
        switch (b) {
            case 11:
                View view = (View) obj2;
                Integer num = (Integer) number;
                Float f = (Float) serializable;
                Float f2 = (Float) serializable2;
                ((ur0) obj3).h0((htc) obj);
                return;
            default:
                vv0 vv0Var = (vv0) obj3;
                htc htcVar = (htc) obj;
                View view2 = (View) obj2;
                Integer num2 = (Integer) number;
                Float f3 = (Float) serializable;
                Float f4 = (Float) serializable2;
                wv0 wv0Var = vv0Var.r;
                if (htcVar.H instanceof TL_stars.StarsTransaction) {
                    djb.t1(vv0Var.getContext(), true, wv0Var.b, wv0.j0(wv0Var), (TL_stars.StarsTransaction) htcVar.H, wv0.k0(wv0Var));
                    return;
                } else if (vv0Var.h) {
                    vv0Var.h = false;
                    vv0Var.a();
                    return;
                } else {
                    return;
                }
        }
    }

    @Override
    public final void n(Canvas canvas, int i) {
        ((a51) this.b).dispatchDrawImplBlur(canvas, i);
    }

    @Override
    public final void onCameraInit() {
        pd1 pd1Var = (pd1) this.b;
        HandlerThread handlerThread = pd1Var.e;
        handlerThread.start();
        pd1Var.f = new Handler(handlerThread.getLooper());
        cn.h3(pd1Var.i0, 0L);
        if (pd1Var.m0()) {
            g9b g9bVar = pd1Var.I;
            if (g9bVar != null) {
                g9bVar.d();
                pd1Var.I = null;
            }
            g9b g9bVar2 = new g9b(new tt4(0.0f));
            pd1Var.I = g9bVar2;
            g9bVar2.b(new jd1(pd1Var, (byte) 1));
            pd1Var.I.a(new dz0(pd1Var, (byte) 3));
            pd1Var.I.m = new h9b(500.0f);
            pd1Var.I.m.a(0.8f);
            pd1Var.I.m.b(250.0f);
            pd1Var.I.h();
        }
    }

    @Override
    public final void p(RecyclerView recyclerView) {
        dg9.a(recyclerView);
    }

    @Override
    public final void s(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        yg0 yg0Var = (yg0) this.b;
        if (z && !z2) {
            yg0Var.b();
        }
    }

    @Override
    public final void w(int i, float f, float f2, ig4 ig4Var) {
        ((Switch) this.b).invalidate();
    }

    @Override
    public final void y(ef efVar, int i) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 3:
                pj0 pj0Var = (pj0) obj;
                try {
                    Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
                    intent.setData(Uri.parse("package:" + a.b.getPackageName()));
                    pj0Var.startActivity(intent);
                    return;
                } catch (Exception e) {
                    tk4.g(e, true);
                    return;
                }
            case 6:
                ((bla) obj).run();
                return;
            case 7:
                ((bla) obj).run();
                return;
            case 8:
                ((f55) obj).run();
                return;
            case 9:
                TLRPC.TL_payments_giveawayInfoResults tL_payments_giveawayInfoResults = (TLRPC.TL_payments_giveawayInfoResults) obj;
                e R = LaunchActivity.R();
                if (R != null) {
                    v55.V0(R, tL_payments_giveawayInfoResults.gift_code_slug, null);
                    return;
                }
                return;
            case 17:
                ((fo7) obj).run();
                return;
            default:
                u91 u91Var = (u91) obj;
                t91 t91Var = new t91((byte) 0, u91Var.getContext(), false);
                t91Var.E();
                t91Var.e0 = false;
                t91Var.setCancelable(false);
                Context context = u91Var.getContext();
                wga wgaVar = new wga(context, (byte) 5);
                ?? imageView = new ImageView(context);
                imageView.setAutoRepeat(true);
                imageView.f(2131624328, 150, 150, null);
                wgaVar.addView((View) imageView, mgf.d(150, 150.0f, 49, 0.0f, 16.0f, 0.0f, 0.0f));
                imageView.d();
                kp kpVar = new kp(context, false, true, true);
                wgaVar.b = kpVar;
                m93 m93Var = m93.g;
                kpVar.b(0.35f, 120L, m93Var);
                kpVar.setGravity(1);
                int i2 = l8c.d5;
                n9c.U(kpVar, i2, null);
                kpVar.setTextSize(cn.M(24.0f));
                kpVar.setTypeface(cn.o());
                wgaVar.addView(kpVar, mgf.d(-1, 32.0f, 49, 0.0f, 176.0f, 0.0f, 0.0f));
                ?? view = new View(context);
                Paint paint = new Paint(1);
                view.a = paint;
                Paint paint2 = new Paint(1);
                view.b = paint2;
                view.d = new io(350L, (View) view, m93Var);
                int i3 = l8c.H6;
                paint.setColor(l8c.v0(null, i3, false));
                paint2.setColor(l8c.q1(0.2f, l8c.v0(null, i3, false)));
                wgaVar.c = view;
                wgaVar.addView((View) view, mgf.d(240, 5.0f, 49, 0.0f, 226.0f, 0.0f, 0.0f));
                TextView textView = new TextView(context);
                textView.setGravity(1);
                rl4.w(textView, i2, null, 1, 16.0f);
                textView.setText(xo6.M0(2131751969, null));
                wgaVar.addView(textView, mgf.d(-1, -2.0f, 49, 0.0f, 261.0f, 0.0f, 0.0f));
                TextView textView2 = new TextView(context);
                textView2.setGravity(1);
                n9c.X(textView2, i2, null);
                ax2.q(14.0f, 1, 2131751968, textView2, null);
                wgaVar.addView(textView2, mgf.d(240, -2.0f, 49, 0.0f, 289.0f, 0.0f, 0.0f));
                wgaVar.f(0.0f);
                t91Var.Q = wgaVar;
                boolean[] zArr = {false};
                float[] fArr = {0.0f};
                boolean[] zArr2 = {false};
                om7 om7Var = new om7(u91Var, wgaVar, fArr, zArr2, (byte) 17);
                long[] jArr = {-1};
                cn.h3(new om7(u91Var, zArr, jArr, t91Var, (byte) 18), 150L);
                da1 da1Var = u91Var.d;
                o oVar = new o(fArr, zArr2, om7Var, (byte) 5);
                s91 s91Var = new s91(zArr, wgaVar, jArr, t91Var, (byte) 0);
                ha1 ha1Var = da1Var.h0;
                if (ha1Var != null) {
                    ha1Var.d();
                }
                o91 o91Var = da1Var.Q;
                if (o91Var != null) {
                    o91Var.e();
                    da1Var.Q.f(false);
                }
                da1Var.getFileLoader().c();
                da1Var.getFileLoader().getClass();
                ok4.N.b(new k91(da1Var, oVar, s91Var, (byte) 0));
                da1Var.h0 = null;
                o91 o91Var2 = da1Var.Q;
                if (o91Var2 != null) {
                    o91Var2.setCacheModel(null);
                    return;
                }
                return;
        }
    }

    @Override
    public final void o() {
    }

    @Override
    public final void r(ImageReceiver imageReceiver) {
    }

    @Override
    public final void A(int i, Drawable drawable) {
    }

    @Override
    public final void v0(float f, int i) {
    }

    @Override
    public final void x(View view, float f, float f2) {
    }
}
