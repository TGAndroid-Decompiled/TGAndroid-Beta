package defpackage;

import android.content.Context;
import android.content.Intent;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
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
import org.telegram.messenger.Utilities;
import org.telegram.messenger.a;
import org.telegram.messenger.camera.CameraView;
import org.telegram.messenger.voip.CallAudioDevice;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.BubbleActivity;
import org.telegram.ui.Components.Switch;
import org.telegram.ui.LaunchActivity;
import org.webrtc.voiceengine.WebRtcAudioRecord;
public final class zg0 implements k05, fe, v94, q56, pfc, lfc, k99, st7, f2d, m18, zl0, j99, qna, pna, tpa, gfb, WebRtcAudioRecord.WebRtcAudioRecordSamplesReadyCallback, w89, CameraView.CameraViewDelegate {
    public final byte a;
    public final Object b;

    public zg0(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void B(int i, float f, float f2, w94 w94Var) {
        ((Switch) this.b).invalidate();
    }

    @Override
    public final t5d R(View view, t5d t5dVar) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 13:
                gs5 H0 = hm.H0(t5dVar, false);
                ss0 ss0Var = ((rs0) obj).d;
                int i = H0.a;
                int i2 = H0.b;
                int i3 = H0.c;
                int i4 = H0.d;
                Rect rect = ss0Var.x;
                if (rect.left != i || rect.top != i2 || rect.right != i3 || rect.bottom != i4) {
                    rect.set(i, i2, i3, i4);
                    FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) ss0Var.n.getLayoutParams();
                    layoutParams.bottomMargin = rect.bottom;
                    layoutParams.leftMargin = rect.left;
                    layoutParams.rightMargin = rect.right;
                    ss0Var.requestLayout();
                    ss0Var.j();
                }
                return t5d.b;
            case 17:
                gz0 gz0Var = (gz0) obj;
                gz0Var.s = t5dVar.a.f(2).d;
                gz0Var.invalidate();
                return t5d.b;
            default:
                gs5 H02 = hm.H0(t5dVar, false);
                n21 n21Var = ((o21) obj).a;
                if (n21Var != null) {
                    n21Var.setPadding(H02.a, H02.b, H02.c, H02.d);
                }
                view.requestLayout();
                return t5d.b;
        }
    }

    @Override
    public final void a(Canvas canvas, RectF rectF, RecyclerView recyclerView) {
        u99 u99Var = (u99) recyclerView;
        ul0.a(u99Var, canvas, rectF, u99Var, (rna) this.b);
    }

    @Override
    public final void b(o18 o18Var) {
        BubbleActivity bubbleActivity = (BubbleActivity) this.b;
        BubbleActivity bubbleActivity2 = BubbleActivity.b0;
        rha.B = false;
        Intent intent = bubbleActivity.V;
        if (intent != null) {
            bubbleActivity.z(intent, bubbleActivity.W, bubbleActivity.Y, true, bubbleActivity.X);
            bubbleActivity.V = null;
        }
        bubbleActivity.T.e0();
        op7.e().k(op7.o0, o18Var);
    }

    @Override
    public final boolean d(int i, View view) {
        wia wiaVar = ((gs0) this.b).a0;
        if (!wiaVar.H.F1 && (view instanceof dma)) {
            s67 messageObject = ((dma) view).getMessageObject();
            if (wiaVar.c(messageObject)) {
                wiaVar.g(messageObject);
                return true;
            }
            wiaVar.e(messageObject);
            return true;
        }
        return false;
    }

    @Override
    public final void e(WebView webView, ry ryVar, Uri uri, boolean z, yw5 yw5Var) {
        String uri2;
        mw0 mw0Var = (mw0) this.b;
        qw0 qw0Var = mw0Var.R;
        if (webView == mw0Var && qw0Var != null) {
            if (webView == qw0Var.a && !ryVar.b) {
                if (uri == null) {
                    uri2 = null;
                } else {
                    uri2 = uri.toString();
                }
                String i = qw0.i(uri2);
                if (qw0Var.u0 && (TextUtils.isEmpty(qw0Var.H0) || !TextUtils.equals(qw0Var.H0, i) || !TextUtils.equals(qw0Var.H0, qw0Var.getOriginHost()))) {
                    qw0Var.e("onBotWebMessage ignored: untrusted origin");
                    return;
                }
                ow0 d = qw0Var.d();
                try {
                    ryVar.b(0);
                    String str = (String) ryVar.c;
                    if (str != null && str.length() <= 1048576) {
                        JSONObject jSONObject = new JSONObject(str);
                        String string = jSONObject.getString("eventType");
                        if (!string.isEmpty() && string.length() <= 128) {
                            hm.c3(new pc7(qw0Var, webView, d, string, jSONObject.optString("eventData", null), (byte) 7));
                            return;
                        } else {
                            qw0Var.e("onBotWebMessage ignored: invalid event type");
                            return;
                        }
                    }
                    qw0Var.e("onBotWebMessage ignored: invalid payload length");
                    return;
                } catch (JSONException e) {
                    fd4.g(e, true);
                    return;
                }
            }
            qw0Var.e("onBotWebMessage ignored: invalid source or payload");
        }
    }

    @Override
    public final void f() {
        ((o05) this.b).g();
    }

    @Override
    public final float g(RecyclerView recyclerView) {
        return rna.j(recyclerView);
    }

    @Override
    public final void h(float f, float f2, int i, View view) {
        d71 d71Var = (d71) this.b;
        ArrayList arrayList = d71Var.c;
        if (((c71) arrayList.get(i)).a == 1) {
            Bundle bundle = new Bundle();
            bundle.putBoolean("onlySelect", true);
            bundle.putBoolean("checkCanWrite", false);
            int i2 = d71Var.e;
            if (i2 == 1) {
                bundle.putInt("dialogsType", 6);
            } else if (i2 == 2) {
                bundle.putInt("dialogsType", 5);
            } else {
                bundle.putInt("dialogsType", 4);
            }
            bundle.putBoolean("allowGlobalSearch", false);
            bl3 bl3Var = new bl3(bundle);
            bl3Var.E2 = new h11(d71Var, bl3Var, (byte) 3);
            d71Var.presentFragment(bl3Var);
        } else if (((c71) arrayList.get(i)).a == 2) {
            u61 u61Var = ((c71) arrayList.get(i)).c;
            kz5 kz5Var = new kz5(d71Var, view.getContext());
            kz5Var.h(false);
            kz5Var.setParentWindow(jk.N(d71Var, kz5Var, view, f, f2));
            kz5Var.setCallback(new a71(d71Var, u61Var, (byte) 1));
        } else if (((c71) arrayList.get(i)).a == 4) {
            ie ieVar = jk.L(d71Var.getParentActivity(), nd6.M0(2131747608, null), nd6.M0(2131747609, null), nd6.M0(2131751531, null), new vs0(d71Var, (byte) 13), null).a;
            ieVar.show();
            ieVar.h();
        }
    }

    @Override
    public final Object i(Integer num, Object obj) {
        wia wiaVar = (wia) this.b;
        Integer num2 = (Integer) obj;
        if (num.intValue() == -1) {
            new js0(wiaVar.a, nd6.M0(2131746388, null), new zf2(wiaVar, (byte) 8)).show();
            return Boolean.TRUE;
        }
        return Boolean.FALSE;
    }

    @Override
    public final void j(Canvas canvas, RectF rectF, float f) {
        m91 m91Var = (m91) ((jcd) this.b).b;
        Paint paint = m91Var.x;
        TextPaint textPaint = m91Var.e;
        paint.setAlpha((int) (80.0f * f));
        float R1 = hm.R1(0.0f, Math.min(rectF.width(), rectF.height()) / 2.0f, f);
        canvas.drawRoundRect(rectF, R1, R1, paint);
        float i = Utilities.i((f - 0.5f) / 0.5f, 1.0f, 0.0f);
        if (i > 0.0f) {
            int alpha = textPaint.getAlpha();
            textPaint.setAlpha((int) (alpha * i));
            canvas.save();
            float min = Math.min(2.0f, Math.min(rectF.height(), rectF.width()) / hm.L(44.0f));
            canvas.scale(min, min, rectF.centerX(), rectF.centerY());
            canvas.drawText(Integer.toString(m91Var.i0 + 1), rectF.centerX(), rectF.centerY() + hm.L(5.0f), textPaint);
            canvas.restore();
            textPaint.setAlpha(alpha);
        }
    }

    @Override
    public final RecyclerView k(View view) {
        return ((l71) this.b).a(view);
    }

    @Override
    public final void l(int i) {
        rha.q().edit().putInt("cache_limit", ((Integer) ((ArrayList) this.b).get(i)).intValue()).apply();
    }

    @Override
    public final void m(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        byte b = this.a;
        Object obj3 = this.b;
        switch (b) {
            case 10:
                View view = (View) obj2;
                Integer num = (Integer) number;
                Float f = (Float) serializable;
                Float f2 = (Float) serializable2;
                ((vp0) obj3).a0((ebc) obj);
                return;
            default:
                zt0 zt0Var = (zt0) obj3;
                ebc ebcVar = (ebc) obj;
                View view2 = (View) obj2;
                Integer num2 = (Integer) number;
                Float f3 = (Float) serializable;
                Float f4 = (Float) serializable2;
                au0 au0Var = zt0Var.r;
                if (ebcVar.H instanceof TL_stars.StarsTransaction) {
                    h2b.l1(zt0Var.getContext(), true, au0Var.b, au0.c0(au0Var), (TL_stars.StarsTransaction) ebcVar.H, au0.d0(au0Var));
                    return;
                } else if (zt0Var.h) {
                    zt0Var.h = false;
                    zt0Var.a();
                    return;
                } else {
                    return;
                }
        }
    }

    @Override
    public final void o(Canvas canvas, int i) {
        ((z21) this.b).dispatchDrawImplBlur(canvas, i);
    }

    @Override
    public final void onCameraInit() {
        nb1 nb1Var = (nb1) this.b;
        HandlerThread handlerThread = nb1Var.e;
        handlerThread.start();
        nb1Var.f = new Handler(handlerThread.getLooper());
        hm.d3(nb1Var.f0, 0L);
        if (nb1Var.f0()) {
            qsa qsaVar = nb1Var.F;
            if (qsaVar != null) {
                qsaVar.d();
                nb1Var.F = null;
            }
            qsa qsaVar2 = new qsa(new bm4(0.0f));
            nb1Var.F = qsaVar2;
            qsaVar2.b(new hb1(nb1Var, (byte) 1));
            nb1Var.F.a(new hx0(nb1Var, (byte) 3));
            nb1Var.F.m = new rsa(500.0f);
            nb1Var.F.m.a(0.8f);
            nb1Var.F.m.b(250.0f);
            nb1Var.F.h();
        }
    }

    @Override
    public final void onWebRtcAudioRecordSamplesReady(WebRtcAudioRecord.AudioSamples audioSamples) {
        CallAudioDevice.a((CallAudioDevice.SamplesCallback) this.b, audioSamples);
    }

    @Override
    public final void p(int i) {
        boolean z;
        byte b;
        fh0 fh0Var = (fh0) this.b;
        o05 o05Var = fh0Var.a;
        c05 c05Var = fh0Var.g;
        if (Build.VERSION.SDK_INT >= 31 && c05Var != null) {
            ArrayList arrayList = c05Var.a;
            if (fh0Var.l || o05.f().a) {
                if (nwd.a(i, 4) || nwd.a(i, 2)) {
                    y05 e = o05Var.e();
                    ViewGroup viewGroup = fh0Var.n;
                    if (viewGroup != null) {
                        e.b(viewGroup.getY(), fh0Var.m.getWidth(), fh0Var.n.getY() + fh0Var.n.getHeight());
                    }
                    c05Var.b = e.b;
                    while (c05Var.b > arrayList.size()) {
                        arrayList.add(new a05(arrayList.size()));
                    }
                    for (int i2 = 0; i2 < c05Var.b; i2++) {
                        a05 a05Var = (a05) arrayList.get(i2);
                        a05Var.a.set(e.c(i2));
                        a05Var.b(c05Var.m, c05Var.n, c05Var.o);
                        a05Var.c(c05Var.k);
                        int i3 = c05Var.p;
                        int i4 = c05Var.q;
                        int i5 = c05Var.r;
                        int i6 = c05Var.s;
                        a05Var.u = i3;
                        a05Var.v = i4;
                        a05Var.w = i5;
                        a05Var.x = i6;
                    }
                }
                c05Var.c = fh0Var.o;
                c05Var.d = fh0Var.m;
                byte b2 = 1;
                if (o05Var.j > 0) {
                    z = true;
                } else {
                    z = false;
                }
                boolean z2 = !z;
                if (c05Var.l != z2) {
                    c05Var.l = z2;
                    if (!z) {
                        b = 5;
                    } else {
                        b = 1;
                    }
                    c05Var.m = b;
                    if (!z) {
                        b2 = 10;
                    }
                    c05Var.n = b2;
                    c05Var.o = Math.max((int) b, (int) b2);
                    for (int i7 = 0; i7 < c05Var.b; i7++) {
                        ((a05) arrayList.get(i7)).b(c05Var.m, c05Var.n, c05Var.o);
                    }
                    c05Var.f();
                }
                int i8 = o05Var.k;
                int i9 = o05Var.l;
                c05Var.t = i8;
                c05Var.u = i9;
                c05Var.f();
                c05Var.e();
                Runnable runnable = fh0Var.j;
                if (runnable != null) {
                    runnable.run();
                }
            }
        }
    }

    @Override
    public final void q(RecyclerView recyclerView) {
        mk9.d(recyclerView);
    }

    @Override
    public final boolean u(View view) {
        return false;
    }

    @Override
    public final void v(ie ieVar, int i) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 2:
                uh0 uh0Var = (uh0) obj;
                try {
                    Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
                    intent.setData(Uri.parse("package:" + a.b.getPackageName()));
                    uh0Var.startActivity(intent);
                    return;
                } catch (Exception e) {
                    fd4.g(e, true);
                    return;
                }
            case 5:
                ((g5a) obj).run();
                return;
            case 6:
                ((g5a) obj).run();
                return;
            case 7:
                ((zw4) obj).run();
                return;
            case 8:
                TLRPC.TL_payments_giveawayInfoResults tL_payments_giveawayInfoResults = (TLRPC.TL_payments_giveawayInfoResults) obj;
                e Q = LaunchActivity.Q();
                if (Q != null) {
                    lx4.a1(Q, tL_payments_giveawayInfoResults.gift_code_slug, null);
                    return;
                }
                return;
            case 16:
                ((pc7) obj).run();
                return;
            default:
                r71 r71Var = (r71) obj;
                q71 q71Var = new q71((byte) 0, r71Var.getContext(), false);
                q71Var.J();
                q71Var.c0 = false;
                q71Var.setCancelable(false);
                Context context = r71Var.getContext();
                su suVar = new su(context, (byte) 4);
                ?? imageView = new ImageView(context);
                imageView.setAutoRepeat(true);
                imageView.f(2131624311, 150, 150, null);
                suVar.addView((View) imageView, dve.d(150, 150.0f, 49, 0.0f, 16.0f, 0.0f, 0.0f));
                imageView.d();
                jo joVar = new jo(context, false, true, true);
                suVar.b = joVar;
                r53 r53Var = r53.g;
                joVar.b(0.35f, 120L, r53Var);
                joVar.setGravity(1);
                int i2 = brb.j5;
                asb.U(joVar, i2, null);
                joVar.setTextSize(hm.L(24.0f));
                joVar.setTypeface(hm.o());
                suVar.addView(joVar, dve.d(-1, 32.0f, 49, 0.0f, 176.0f, 0.0f, 0.0f));
                ?? view = new View(context);
                Paint paint = new Paint(1);
                view.a = paint;
                Paint paint2 = new Paint(1);
                view.b = paint2;
                view.d = new mn(350L, (View) view, r53Var);
                int i3 = brb.N6;
                paint.setColor(brb.w0(null, i3, false));
                paint2.setColor(brb.p1(0.2f, brb.w0(null, i3, false)));
                suVar.c = view;
                suVar.addView((View) view, dve.d(240, 5.0f, 49, 0.0f, 226.0f, 0.0f, 0.0f));
                TextView textView = new TextView(context);
                textView.setGravity(1);
                te4.w(textView, i2, null, 1, 16.0f);
                textView.setText(nd6.M0(2131751979, null));
                suVar.addView(textView, dve.d(-1, -2.0f, 49, 0.0f, 261.0f, 0.0f, 0.0f));
                TextView textView2 = new TextView(context);
                textView2.setGravity(1);
                asb.X(textView2, i2, null);
                ht2.r(14.0f, 1, 2131751978, textView2, null);
                suVar.addView(textView2, dve.d(240, -2.0f, 49, 0.0f, 289.0f, 0.0f, 0.0f));
                suVar.f(0.0f);
                q71Var.O = suVar;
                boolean[] zArr = {false};
                float[] fArr = {0.0f};
                boolean[] zArr2 = {false};
                rb7 rb7Var = new rb7(r71Var, suVar, fArr, zArr2, (byte) 17);
                long[] jArr = {-1};
                hm.d3(new rb7(r71Var, zArr, jArr, q71Var, (byte) 18), 150L);
                z71 z71Var = r71Var.d;
                p pVar = new p(fArr, zArr2, rb7Var, (byte) 5);
                p71 p71Var = new p71(zArr, suVar, jArr, q71Var, (byte) 0);
                d81 d81Var = z71Var.e0;
                if (d81Var != null) {
                    d81Var.d();
                }
                l71 l71Var = z71Var.N;
                if (l71Var != null) {
                    l71Var.e();
                    z71Var.N.f(false);
                }
                z71Var.getFileLoader().c();
                z71Var.getFileLoader().getClass();
                ad4.K.c(new h71(z71Var, pVar, p71Var, (byte) 0));
                z71Var.e0 = null;
                l71 l71Var2 = z71Var.N;
                if (l71Var2 != null) {
                    l71Var2.setCacheModel(null);
                    return;
                }
                return;
        }
    }

    @Override
    public final void n() {
    }

    @Override
    public final void X(float f, int i) {
    }

    @Override
    public final void r(View view, float f, float f2) {
    }
}
