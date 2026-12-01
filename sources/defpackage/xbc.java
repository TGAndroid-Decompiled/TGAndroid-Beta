package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Point;
import android.graphics.Shader;
import android.net.Uri;
import android.text.TextUtils;
import android.view.TextureView;
import android.view.ViewGroup;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.concurrent.CountDownLatch;
import org.telegram.messenger.video.VideoAds;
import org.telegram.messenger.voip.VideoCapturerDevice;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.Components.UndoView;
import org.telegram.ui.Dictation.DictationAsr;
import org.telegram.ui.TwoStepVerificationActivity;
import org.telegram.ui.p;
import org.webrtc.VideoFileRenderer;
import org.webrtc.VideoFrame;
import org.webrtc.VideoSource;
public final class xbc implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;

    public xbc(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override
    public final void run() {
        TLObject b2;
        TLObject b22;
        rcb rcbVar;
        vn3 vn3Var;
        int i;
        ArrayList arrayList = null;
        int i2 = 0;
        switch (this.a) {
            case 0:
                ((TwoStepVerificationActivity) this.b).q0((byte[]) this.c);
                return;
            case 1:
                ((TwoStepVerificationActivity) this.b).p0((TLRPC.TL_error) this.c);
                return;
            case 2:
                ((TwoStepVerificationActivity) this.b).i0((TL_account.updatePasswordSettings) this.c);
                return;
            case 3:
                ((scc) this.b).s0((String) this.c);
                return;
            case 4:
                Runnable runnable = (Runnable) this.c;
                rl2[] rl2VarArr = ((scc) this.b).x.f;
                int length = rl2VarArr.length;
                while (i2 < length) {
                    rl2VarArr[i2].D(0.0f);
                    i2++;
                }
                runnable.run();
                return;
            case 5:
                UndoView undoView = (UndoView) this.b;
                TLObject tLObject = (TLObject) this.c;
                int i3 = UndoView.j0;
                if (tLObject instanceof TLRPC.PaymentReceipt) {
                    undoView.s.presentFragment(new p((TLRPC.PaymentReceipt) tLObject));
                    return;
                }
                return;
            case 6:
                ((fdc) this.b).E.onClick((ypb) this.c);
                return;
            case 7:
                bgc bgcVar = (bgc) this.b;
                TLObject tLObject2 = (TLObject) this.c;
                bgcVar.getClass();
                if (tLObject2 != null) {
                    bgcVar.q0 = ((TLRPC.TL_defaultHistoryTTL) tLObject2).period / 60;
                    bgcVar.getNotificationCenter().k(325, new Object[0]);
                    bgcVar.r0 = false;
                    bgcVar.s0 = System.currentTimeMillis();
                    return;
                }
                return;
            case 8:
                fgc fgcVar = (fgc) this.b;
                TLObject tLObject3 = (TLObject) this.c;
                ArrayList arrayList2 = fgcVar.e;
                ArrayList arrayList3 = fgcVar.d;
                if (tLObject3 instanceof TLRPC.messages_Chats) {
                    arrayList3.clear();
                    arrayList3.addAll(((TLRPC.messages_Chats) tLObject3).chats);
                }
                fg7.s1(fgcVar.a).c4(arrayList3, false);
                fgcVar.c = false;
                fgcVar.b = true;
                int size = arrayList2.size();
                while (i2 < size) {
                    Object obj = arrayList2.get(i2);
                    i2++;
                    ((Runnable) obj).run();
                }
                arrayList2.clear();
                return;
            case 9:
                vgc vgcVar = (vgc) this.b;
                TLObject tLObject4 = (TLObject) this.c;
                ArrayList arrayList4 = vgcVar.a2;
                arrayList4.clear();
                vgcVar.m2 = -1;
                if (tLObject4 instanceof TLRPC.TL_contacts_found) {
                    TLRPC.TL_contacts_found tL_contacts_found = (TLRPC.TL_contacts_found) tLObject4;
                    fg7 s1 = fg7.s1(vgcVar.a);
                    s1.j4(tL_contacts_found.users, false);
                    s1.c4(tL_contacts_found.chats, false);
                    HashSet hashSet = new HashSet();
                    ArrayList<TLRPC.Peer> arrayList5 = tL_contacts_found.my_results;
                    int size2 = arrayList5.size();
                    int i4 = 0;
                    while (i4 < size2) {
                        TLRPC.Peer peer = arrayList5.get(i4);
                        i4++;
                        long n = bh3.n(peer);
                        if (!hashSet.contains(Long.valueOf(n)) && (b22 = s1.b2(n)) != null) {
                            arrayList4.add(b22);
                            hashSet.add(Long.valueOf(n));
                        }
                    }
                    ArrayList<TLRPC.Peer> arrayList6 = tL_contacts_found.results;
                    int size3 = arrayList6.size();
                    while (i2 < size3) {
                        TLRPC.Peer peer2 = arrayList6.get(i2);
                        i2++;
                        long n2 = bh3.n(peer2);
                        if (!hashSet.contains(Long.valueOf(n2)) && (b2 = s1.b2(n2)) != null) {
                            arrayList4.add(b2);
                            hashSet.add(Long.valueOf(n2));
                        }
                    }
                }
                vgcVar.b1(true, true);
                return;
            case 10:
                bb6 bb6Var = (bb6) this.c;
                if (((dga) this.b).a instanceof i2) {
                    bb6Var.cancel(false);
                    return;
                }
                return;
            case 11:
                ((VideoAds) this.b).lambda$showPremium$19((np8) this.c);
                return;
            case 12:
                ((VideoAds) this.b).lambda$load$0((TLObject) this.c);
                return;
            case 13:
                ((VideoAds) this.b).lambda$show$16((shc) this.c);
                return;
            case 14:
                xg5.U0((Context) this.b, null, (c73) this.c, null);
                return;
            case 15:
                VideoCapturerDevice.lambda$checkScreenCapturerSize$1((VideoCapturerDevice) this.b, (Point) this.c);
                return;
            case 16:
                VideoFileRenderer.a((VideoFileRenderer) this.b, (VideoFrame) this.c);
                return;
            case 17:
                VideoFileRenderer.c((VideoFileRenderer) this.b, (CountDownLatch) this.c);
                return;
            case 18:
                okc okcVar = (okc) this.b;
                l74 l74Var = (l74) this.c;
                Throwable cause = l74Var.getCause();
                if ((cause instanceof sp6) && (cause.toString().contains("av1") || cause.toString().contains("av01"))) {
                    ae4.g(l74Var, true);
                    ae4.d("av1 codec failed, we think this codec is not supported");
                    fg7.e1().edit().putBoolean("unsupport_video/av01", true).commit();
                    HashMap hashMap = okc.n0;
                    if (hashMap != null) {
                        hashMap.clear();
                    }
                    ArrayList arrayList7 = okcVar.O;
                    if (arrayList7 != null) {
                        int i5 = 0;
                        while (i5 < arrayList7.size()) {
                            lkc lkcVar = (lkc) arrayList7.get(i5);
                            int i6 = 0;
                            while (true) {
                                ArrayList arrayList8 = lkcVar.d;
                                if (i6 < arrayList8.size()) {
                                    nkc nkcVar = (nkc) arrayList8.get(i6);
                                    if (!TextUtils.isEmpty(nkcVar.m) && !okc.C0(nkcVar.m)) {
                                        arrayList8.remove(i6);
                                        i6--;
                                    }
                                    i6++;
                                } else {
                                    if (arrayList8.isEmpty()) {
                                        arrayList7.remove(i5);
                                        i5--;
                                    }
                                    i5++;
                                }
                            }
                        }
                        arrayList = arrayList7;
                    }
                    okcVar.O = arrayList;
                    if (arrayList != null) {
                        okcVar.j0(arrayList, okcVar.P);
                        return;
                    }
                    return;
                }
                TextureView textureView = okcVar.n;
                if (textureView != null && ((!okcVar.F && (cause instanceof up6)) || (cause instanceof ykb))) {
                    okcVar.F = true;
                    if (okcVar.d != null) {
                        ViewGroup viewGroup = (ViewGroup) textureView.getParent();
                        if (viewGroup != null) {
                            int indexOfChild = viewGroup.indexOfChild(okcVar.n);
                            viewGroup.removeView(okcVar.n);
                            viewGroup.addView(okcVar.n, indexOfChild);
                        }
                        bq3 bq3Var = okcVar.b;
                        if (bq3Var != null) {
                            bq3Var.postRunnable(new ixb(okcVar, (byte) 21));
                            return;
                        }
                        z74 z74Var = okcVar.d;
                        TextureView textureView2 = okcVar.n;
                        z74Var.y1();
                        if (textureView2 != null && textureView2 == z74Var.X) {
                            z74Var.y1();
                            z74Var.i1();
                            z74Var.q1(null);
                            z74Var.f1(0, 0);
                        }
                        okcVar.d.s1(okcVar.n);
                        ArrayList arrayList9 = okcVar.O;
                        if (arrayList9 != null) {
                            okcVar.j0(arrayList9, okcVar.P);
                        } else {
                            boolean z = okcVar.W;
                            Uri uri = okcVar.S;
                            String str = okcVar.U;
                            if (z) {
                                okcVar.k0(uri, str, okcVar.T, okcVar.V);
                            } else {
                                okcVar.i0(uri, str);
                            }
                        }
                        okcVar.g0();
                        return;
                    }
                    return;
                }
                okcVar.K.onError(okcVar, l74Var);
                return;
            case 19:
                ((okc) ((er9) this.b).f).L.s(true, (float[]) this.c);
                return;
            case 20:
                pkc pkcVar = (pkc) this.b;
                if (pkcVar.b == ((rcb[]) this.c)[0]) {
                    if (fg7.e1().getBoolean("asr_video_captions", false) && (vn3Var = (rcbVar = pkcVar.b).f) != null && (DictationAsr.B((tn3) vn3Var.b) || DictationAsr.z((tn3) rcbVar.f.b))) {
                        pkcVar.b();
                    }
                    pkcVar.a.a();
                    return;
                }
                return;
            case 21:
                pkc pkcVar2 = (pkc) this.b;
                if (pkcVar2.b == ((rcb) this.c) && pkcVar2.d) {
                    pkcVar2.d();
                    return;
                }
                return;
            case 22:
                String str2 = jhc.a;
                ((u74) ((zkc) ((whb) this.b).c)).a.G.M((sl2) this.c);
                return;
            case 23:
                klc klcVar = (klc) this.c;
                String str3 = jhc.a;
                z74 z74Var2 = ((u74) ((zkc) ((whb) this.b).c)).a;
                z74Var2.k0 = klcVar;
                z74Var2.m.e(25, new ib3(klcVar));
                return;
            case 24:
                String str4 = jhc.a;
                kb3 kb3Var = ((u74) ((zkc) ((whb) this.b).c)).a.s;
                tj U = kb3Var.U();
                kb3Var.V(U, 1030, new kv2(U, (Exception) this.c, (byte) 18));
                return;
            case 25:
                String str5 = jhc.a;
                kb3 kb3Var2 = ((u74) ((zkc) ((whb) this.b).c)).a.s;
                tj U2 = kb3Var2.U();
                kb3Var2.V(U2, 1019, new kv2(U2, (String) this.c, (byte) 25));
                return;
            case 26:
                clc clcVar = (clc) this.b;
                vd4.H(clcVar.s);
                gl.d3(new xbc(clcVar, vd4.J((TLRPC.Document) this.c), (byte) 27));
                return;
            case 27:
                clc clcVar2 = (clc) this.b;
                clcVar2.e = (File) this.c;
                clcVar2.a();
                return;
            case 28:
                glc glcVar = (glc) this.b;
                Bitmap bitmap = (Bitmap) this.c;
                if (bitmap != null) {
                    if (glcVar.x != null) {
                        Bitmap bitmap2 = glcVar.w;
                        if (bitmap2 != null) {
                            bitmap2.recycle();
                        }
                        glcVar.w = glcVar.x;
                    }
                    glcVar.x = bitmap;
                    Bitmap bitmap3 = glcVar.x;
                    Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                    BitmapShader bitmapShader = new BitmapShader(bitmap3, tileMode, tileMode);
                    glcVar.H = bitmapShader;
                    bitmapShader.setLocalMatrix(glcVar.M);
                    glcVar.K.setShader(glcVar.H);
                    glcVar.invalidate();
                    int M = gl.M(150.0f);
                    float width = bitmap.getWidth() / bitmap.getHeight();
                    if (width > 1.0f) {
                        i = (int) (M / width);
                    } else {
                        M = (int) (M * width);
                        i = M;
                    }
                    ViewGroup.LayoutParams layoutParams = glcVar.getLayoutParams();
                    if (glcVar.getVisibility() != 0 || layoutParams.width != M || layoutParams.height != i) {
                        layoutParams.width = M;
                        layoutParams.height = i;
                        glcVar.setVisibility(0);
                        glcVar.requestLayout();
                    }
                }
                glcVar.f = null;
                return;
            default:
                ((VideoSource) this.b).lambda$setVideoProcessor$2((VideoFrame) this.c);
                return;
        }
    }
}
