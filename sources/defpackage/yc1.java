package defpackage;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Bundle;
import android.util.Log;
import android.util.Pair;
import android.view.View;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.io.Serializable;
import java.net.ConnectException;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.UnknownHostException;
import java.util.ArrayList;
import java.util.zip.GZIPInputStream;
import java.util.zip.GZIPOutputStream;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.camera.CameraController;
import org.telegram.tgnet.ResultCallback;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_stats;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
import org.telegram.ui.Components.UndoView;
import org.telegram.ui.LaunchActivity;
public final class yc1 implements fe, jd1, bb3, pfc, jp5, a16, b69, fh7, cr0, bs5, k99, CameraController.VideoTakeCallback, ka8, hfb, ol4, ResultCallback {
    public final byte a;
    public final Object b;

    public yc1(nr1 nr1Var, boolean z) {
        this.a = (byte) 11;
        this.b = nr1Var;
    }

    @Override
    public final void A(boolean z) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 11:
                zv1 zv1Var = ((nr1) obj).b.b;
                zv1Var.Ia(zv1Var.s4, true);
                return;
            case 12:
                zv1 zv1Var2 = ((xt1) obj).m1;
                if (z) {
                    zv1Var2.i6();
                    UndoView undoView = zv1Var2.N3;
                    if (undoView != null) {
                        undoView.j(76, 0L, null);
                        return;
                    }
                    return;
                }
                return;
            default:
                hh2 hh2Var = ((zg2) obj).m1;
                if (z && hh2.c0(hh2Var) != null) {
                    e eVar = (e) hh2.e0(hh2Var).getFragmentStack().get(hh2.d0(hh2Var).getFragmentStack().size() - 2);
                    if (eVar instanceof ja2) {
                        eVar.removeSelfFromStack();
                        Bundle bundle = new Bundle();
                        bundle.putLong("chat_id", hh2Var.N);
                        ja2 ja2Var = new ja2(bundle);
                        ja2Var.q0(hh2Var.r);
                        ((ActionBarLayout) hh2.g0(hh2Var)).b(hh2.f0(hh2Var).getFragmentStack().size() - 1, ja2Var);
                        hh2Var.finishFragment();
                        ja2Var.c.j(76, 0L, null);
                        return;
                    }
                    hh2Var.finishFragment();
                    return;
                }
                return;
        }
    }

    @Override
    public final void D(long j, int i, g88 g88Var) {
        g88Var.run();
    }

    @Override
    public final void a(cb3 cb3Var) {
        cf1 cf1Var = (cf1) cb3Var;
        cf1Var.clear();
        ((df1) this.b).b.add(cf1Var);
    }

    @Override
    public final boolean b(dj4 dj4Var, int i, Bundle bundle) {
        wz1 wz1Var = (wz1) this.b;
        ChatActivityEnterView chatActivityEnterView = wz1Var.g2;
        if (chatActivityEnterView.b8) {
            return true;
        }
        int i2 = c21.a;
        if (Build.VERSION.SDK_INT >= 25 && (i & 1) != 0) {
            try {
                ((ds5) dj4Var.b).g();
            } catch (Exception unused) {
                return false;
            }
        }
        ds5 ds5Var = (ds5) dj4Var.b;
        if (!ds5Var.getDescription().hasMimeType("image/gif") && !jaa.w0(ds5Var.e(), null)) {
            wz1Var.J(ds5Var.e(), ds5Var.getDescription().getMimeType(0));
            return true;
        } else if (chatActivityEnterView.c()) {
            jk.J(chatActivityEnterView.D3, chatActivityEnterView.E3.a(), new h11(wz1Var, dj4Var, (byte) 23), chatActivityEnterView.K4);
            return true;
        } else {
            wz1Var.L(dj4Var, true, 0, 0);
            return true;
        }
    }

    @Override
    public final void c(ArrayList arrayList) {
        jq1 jq1Var = (jq1) this.b;
        zv1 zv1Var = jq1Var.p;
        if (zv1Var.getParentActivity() != null && zv1Var.getParentActivity() != null) {
            iq1 iq1Var = new iq1(jq1Var, zv1Var, zv1Var.getParentActivity(), zv1Var.Ca, arrayList);
            boolean Y7 = zv1Var.Y7();
            iq1Var.i0 = Y7;
            iq1Var.n = Y7;
            iq1Var.p0 = false;
            zv1Var.M5(false);
            zv1Var.showDialog(iq1Var);
        }
    }

    @Override
    public final boolean d(int i, View view) {
        Object O;
        v42 v42Var = (v42) this.b;
        aa9 adapter = v42Var.r.getAdapter();
        n42 n42Var = v42Var.w;
        if (adapter == n42Var) {
            O = n42Var.E(i);
        } else {
            u42 u42Var = v42Var.E;
            O = u42Var.O(u42Var.S(i), u42Var.Q(i));
        }
        return v42Var.T(view, O);
    }

    public final se1 e(oz6 oz6Var) {
        InputStream inputStream;
        te1 te1Var = (te1) this.b;
        URL url = (URL) oz6Var.b;
        String c = zve.c("CctTransportBackend");
        if (Log.isLoggable(c, 4)) {
            Log.i(c, String.format("Making request to: %s", url));
        }
        HttpURLConnection httpURLConnection = (HttpURLConnection) url.openConnection();
        httpURLConnection.setConnectTimeout(30000);
        httpURLConnection.setReadTimeout(130000);
        httpURLConnection.setDoOutput(true);
        httpURLConnection.setInstanceFollowRedirects(false);
        httpURLConnection.setRequestMethod("POST");
        httpURLConnection.setRequestProperty("User-Agent", "datatransport/3.3.0 android/");
        httpURLConnection.setRequestProperty("Content-Encoding", "gzip");
        httpURLConnection.setRequestProperty("Content-Type", "application/json");
        httpURLConnection.setRequestProperty("Accept-Encoding", "gzip");
        String str = (String) oz6Var.d;
        if (str != null) {
            httpURLConnection.setRequestProperty("X-Goog-Api-Key", str);
        }
        try {
            OutputStream outputStream = httpURLConnection.getOutputStream();
            try {
                GZIPOutputStream gZIPOutputStream = new GZIPOutputStream(outputStream);
                dj4 dj4Var = te1Var.a;
                BufferedWriter bufferedWriter = new BufferedWriter(new OutputStreamWriter(gZIPOutputStream));
                ry5 ry5Var = (ry5) dj4Var.b;
                xy5 xy5Var = new xy5(bufferedWriter, ry5Var.a, ry5Var.b, ry5Var.c, ry5Var.d);
                xy5Var.h((y80) oz6Var.c);
                xy5Var.j();
                xy5Var.b.flush();
                gZIPOutputStream.close();
                if (outputStream != null) {
                    outputStream.close();
                }
                int responseCode = httpURLConnection.getResponseCode();
                Integer valueOf = Integer.valueOf(responseCode);
                String c2 = zve.c("CctTransportBackend");
                if (Log.isLoggable(c2, 4)) {
                    Log.i(c2, String.format("Status Code: %d", valueOf));
                }
                zve.a(httpURLConnection.getHeaderField("Content-Type"), "CctTransportBackend", "Content-Type: %s");
                zve.a(httpURLConnection.getHeaderField("Content-Encoding"), "CctTransportBackend", "Content-Encoding: %s");
                if (responseCode != 302 && responseCode != 301 && responseCode != 307) {
                    if (responseCode != 200) {
                        return new se1(responseCode, null, 0L);
                    }
                    InputStream inputStream2 = httpURLConnection.getInputStream();
                    try {
                        if ("gzip".equals(httpURLConnection.getHeaderField("Content-Encoding"))) {
                            inputStream = new GZIPInputStream(inputStream2);
                        } else {
                            inputStream = inputStream2;
                        }
                        se1 se1Var = new se1(responseCode, null, eb0.a(new BufferedReader(new InputStreamReader(inputStream))).a);
                        if (inputStream != null) {
                            inputStream.close();
                        }
                        if (inputStream2 != null) {
                            inputStream2.close();
                        }
                        return se1Var;
                    } catch (Throwable th) {
                        if (inputStream2 != null) {
                            try {
                                inputStream2.close();
                            } catch (Throwable th2) {
                                th.addSuppressed(th2);
                            }
                        }
                        throw th;
                    }
                }
                return new se1(responseCode, new URL(httpURLConnection.getHeaderField("Location")), 0L);
            } catch (Throwable th3) {
                if (outputStream != null) {
                    try {
                        outputStream.close();
                    } catch (Throwable th4) {
                        th3.addSuppressed(th4);
                    }
                }
                throw th3;
            }
        } catch (ConnectException e) {
            e = e;
            zve.b("CctTransportBackend", "Couldn't open connection, returning with 500", e);
            return new se1(500, null, 0L);
        } catch (UnknownHostException e2) {
            e = e2;
            zve.b("CctTransportBackend", "Couldn't open connection, returning with 500", e);
            return new se1(500, null, 0L);
        } catch (IOException e3) {
            e = e3;
            zve.b("CctTransportBackend", "Couldn't encode request, returning with 400", e);
            return new se1(400, null, 0L);
        } catch (t44 e4) {
            e = e4;
            zve.b("CctTransportBackend", "Couldn't encode request, returning with 400", e);
            return new se1(400, null, 0L);
        }
    }

    public final void f(String str) {
        zv1 zv1Var = ((iu1) this.b).R;
        if (str.startsWith("@")) {
            zv1Var.getMessagesController().I3(str.substring(1), zv1Var, 0, null);
        } else if (!str.startsWith("#") && !str.startsWith("$")) {
            if (str.startsWith("/")) {
                zv1Var.a0.N1(null, str, false, false);
                if (zv1Var.a0.getFieldText() == null) {
                    zv1Var.E7(false);
                    return;
                }
                return;
            }
            zv1Var.Pa(0, str, null, null, false);
        } else {
            bl3 bl3Var = new bl3(null);
            bl3Var.p2 = str;
            zv1Var.presentFragment(bl3Var);
        }
    }

    @Override
    public final boolean l(long j, int i, int i2, int i3, ifb ifbVar) {
        e92 e92Var = (e92) ((d92) this.b).T;
        ImageReceiver imageReceiver = e92Var.a;
        ifbVar.c = imageReceiver;
        ifbVar.l = imageReceiver;
        d92 d92Var = e92Var.H;
        ifbVar.m = d92Var;
        boolean z = d92Var.w;
        e92 e92Var2 = e92Var.L.e;
        ifbVar.a = e92Var2;
        ifbVar.k = e92Var2.getAlpha();
        ifbVar.h = 0.0f;
        ifbVar.i = hm.q.y;
        ifbVar.g = (View) e92Var.getParent();
        return true;
    }

    @Override
    public final void m(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        dk1 dk1Var = (dk1) this.b;
        ebc ebcVar = (ebc) obj;
        View view = (View) obj2;
        Integer num = (Integer) number;
        Float f = (Float) serializable;
        Float f2 = (Float) serializable2;
        fk1 fk1Var = dk1Var.f;
        Object obj3 = ebcVar.H;
        if (obj3 instanceof TL_stars.StarsTransaction) {
            h2b.l1(dk1Var.getContext(), true, fk1Var.e, dk1Var.c, (TL_stars.StarsTransaction) ebcVar.H, dk1Var.b);
        } else if (obj3 instanceof TL_stats.BroadcastRevenueTransaction) {
            jk1.N(dk1Var.getContext(), dk1Var.c, (TL_stats.BroadcastRevenueTransaction) ebcVar.H, fk1Var.e, dk1Var.b);
        }
    }

    @Override
    public final void n(Exception exc) {
        ((er0) this.b).setClickable(false);
    }

    @Override
    public final void onComplete(Object obj) {
        gg2 gg2Var = (gg2) this.b;
        Pair pair = (Pair) obj;
        if (pair != null) {
            gg2Var.a.put((Long) pair.first, (Bitmap) pair.second);
        }
    }

    @Override
    public final void onFinishVideoRecording(String str, long j) {
        int i;
        int i2;
        lq6 lq6Var;
        h62 h62Var = (h62) this.b;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = h62Var.e;
        o22 o22Var = chatAttachAlertPhotoLayout.b;
        if (h62Var.a != null && !o22Var.P1 && chatAttachAlertPhotoLayout.Q != null) {
            ChatAttachAlertPhotoLayout.x1 = false;
            try {
                BitmapFactory.Options options = new BitmapFactory.Options();
                options.inJustDecodeBounds = true;
                BitmapFactory.decodeFile(new File(str).getAbsolutePath(), options);
                i = options.outWidth;
                try {
                    i2 = options.outHeight;
                } catch (Exception unused) {
                    i2 = 0;
                    int i3 = i;
                    int i4 = ChatAttachAlertPhotoLayout.B1;
                    ChatAttachAlertPhotoLayout.B1 = i4 - 1;
                    lq6Var = new lq6(i4, h62Var.a.getAbsolutePath(), 0, true, i3, i2);
                    lq6Var.E = (int) (((float) j) / 1000.0f);
                    lq6Var.c = str;
                    if (o22Var.N2 != 0) {
                        dq6 dq6Var = new dq6();
                        lq6Var.A = dq6Var;
                        dq6Var.l = true;
                        dq6Var.u = false;
                        dq6Var.v = 1.0f;
                    }
                    chatAttachAlertPhotoLayout.n0(lq6Var, false, false);
                }
            } catch (Exception unused2) {
                i = 0;
            }
            int i32 = i;
            int i42 = ChatAttachAlertPhotoLayout.B1;
            ChatAttachAlertPhotoLayout.B1 = i42 - 1;
            lq6Var = new lq6(i42, h62Var.a.getAbsolutePath(), 0, true, i32, i2);
            lq6Var.E = (int) (((float) j) / 1000.0f);
            lq6Var.c = str;
            if (o22Var.N2 != 0 && chatAttachAlertPhotoLayout.Q.isFrontface()) {
                dq6 dq6Var2 = new dq6();
                lq6Var.A = dq6Var2;
                dq6Var2.l = true;
                dq6Var2.u = false;
                dq6Var2.v = 1.0f;
            }
            chatAttachAlertPhotoLayout.n0(lq6Var, false, false);
        }
    }

    @Override
    public final boolean run() {
        TLRPC.Message message;
        af5 af5Var;
        bd2 bd2Var = (bd2) this.b;
        s67 s67Var = bd2Var.Q5;
        if (s67Var != null && (message = s67Var.k) != null) {
            if (s67Var.D != 29 || ((af5Var = bd2Var.X5) != null && af5Var.i)) {
                if ((message.noforwards && !s67.c3(message)) || bd2Var.Q5.R4() || bd2Var.Q5.y2()) {
                    return true;
                }
                return false;
            }
            return true;
        }
        return false;
    }

    @Override
    public final void v(ie ieVar, int i) {
        int i2;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                seb sebVar = ((ieb) ((bd1) obj)).S1;
                heb hebVar = sebVar.Y0;
                if (hebVar != null) {
                    hebVar.s(null, null, true);
                }
                wdb wdbVar = sebVar.w1;
                if (wdbVar != null) {
                    wdbVar.n0();
                }
                ieb iebVar = sebVar.d1;
                if (iebVar != null) {
                    iebVar.setHasRoundVideo(false);
                }
                zab zabVar = sebVar.L1;
                if (zabVar != null) {
                    File file = zabVar.o0;
                    if (file != null) {
                        try {
                            file.delete();
                        } catch (Exception unused) {
                        }
                        zabVar = sebVar.L1;
                        zabVar.o0 = null;
                    }
                    if (zabVar.p0 != null) {
                        try {
                            new File(sebVar.L1.p0).delete();
                        } catch (Exception unused2) {
                        }
                        sebVar.L1.p0 = null;
                        return;
                    }
                    return;
                }
                return;
            case 4:
                ((gj1) obj).i0(ieVar);
                return;
            case 8:
                ((hn1) obj).run();
                return;
            case 10:
                zv1 zv1Var = ((or1) obj).b;
                zv1Var.finishFragment();
                zv1Var.getNotificationCenter().k(128, zv1Var.e4);
                return;
            case 14:
                zv1 zv1Var2 = ((du1) obj).a.R;
                i2 = ((e) zv1Var2).currentAccount;
                gg2.e(i2).a(zv1Var2.l6, true, true);
                return;
            case 15:
                ((qz1) obj).a.V0.p();
                return;
            case 17:
                ((zy1) obj).run();
                ye7.f1().edit().putBoolean("trimvoicehint", false).apply();
                return;
            case 21:
                ((d82) obj).b.dismiss();
                return;
            case 22:
                ((l72) obj).a.F.p();
                return;
            case 24:
                ((pa2) obj).b.e0();
                return;
            case 25:
                rb2 rb2Var = (rb2) obj;
                boolean z = rb2Var.s;
                if (!z || rb2Var.h.linked_chat_id != 0) {
                    ie[] ieVarArr = {new ie(3, null, rb2Var.getParentActivity())};
                    TLRPC.TL_channels_setDiscussionGroup tL_channels_setDiscussionGroup = new TLRPC.TL_channels_setDiscussionGroup();
                    if (z) {
                        tL_channels_setDiscussionGroup.broadcast = ye7.j1(rb2Var.f);
                        tL_channels_setDiscussionGroup.group = new TLRPC.TL_inputChannelEmpty();
                    } else {
                        tL_channels_setDiscussionGroup.broadcast = new TLRPC.TL_inputChannelEmpty();
                        tL_channels_setDiscussionGroup.group = ye7.j1(rb2Var.f);
                    }
                    hm.d3(new fb2(rb2Var, ieVarArr, rb2Var.getConnectionsManager().sendRequest(tL_channels_setDiscussionGroup, new qm(rb2Var, ieVarArr, (byte) 21)), (byte) 0), 500L);
                    return;
                }
                return;
            default:
                ((mf) obj).a(1);
                return;
        }
    }

    @Override
    public final void w(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        q49 y;
        am1 am1Var;
        dm1 dm1Var = (dm1) this.b;
        if (z && (y = dm1Var.J.y()) != null) {
            s67 s67Var = dm1Var.Q0;
            if (s67Var != null && !s67Var.o1) {
                s67Var.o1 = true;
                y.I(0, false, false);
                hm.c3(new zl1(y, (byte) 0));
                if (s67Var.n1 || dm1Var.M1) {
                    s67Var.n1 = false;
                    dm1Var.M1 = false;
                    try {
                        dm1Var.performHapticFeedback(3, 2);
                    } catch (Exception unused) {
                    }
                    if (dm1Var.getContext() instanceof LaunchActivity) {
                        ((LaunchActivity) dm1Var.getContext()).w0.c(false);
                    }
                    TLRPC.VideoSize videoSize = dm1Var.J1;
                    if (videoSize != null && (am1Var = dm1Var.g1) != null) {
                        am1Var.r(dm1Var, dm1Var.I1, videoSize);
                    }
                }
            } else if (y.b0 < 1) {
                y.stop();
                y.I(y.e[0] - 1, false, false);
            }
        }
    }

    @Override
    public final void onError(TLRPC.TL_error tL_error) {
    }

    public yc1(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void j(boolean z) {
    }

    @Override
    public final void onError(Throwable th) {
    }

    @Override
    public final void t(ImageReceiver imageReceiver) {
    }

    @Override
    public final void G(int i, Drawable drawable) {
    }
}
