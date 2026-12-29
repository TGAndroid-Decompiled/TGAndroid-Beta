package defpackage;

import android.graphics.SurfaceTexture;
import java.util.ArrayList;
import org.telegram.messenger.camera.CameraController;
import org.telegram.messenger.camera.CameraSession;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Dictation.DictationAsr;
public final class yh7 implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;

    public yh7(hx0 hx0Var, TLObject tLObject, String[] strArr, TLRPC.TL_error tL_error, ze zeVar) {
        this.a = (byte) 8;
        this.b = hx0Var;
        this.d = tLObject;
        this.e = strArr;
        this.c = tL_error;
        this.f = zeVar;
    }

    private final void a() {
        ob2 ob2Var = (ob2) this.b;
        String str = (String) this.d;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) this.c;
        TLObject tLObject = (TLObject) this.e;
        wsd wsdVar = (wsd) this.f;
        ob2Var.l0 = 0;
        String str2 = ob2Var.m0;
        if (str2 != null && str2.equals(str)) {
            if (tL_error == null) {
                if (mob.d(psb.boolTrue, tLObject)) {
                    ob2Var.h.setText(fj6.a0("LinkAvailable", null, 2131748560, str));
                    ob2Var.h.setTextColorByKey(yle.q6);
                    ob2Var.o0 = true;
                    return;
                }
            } else if ("USERNAME_INVALID".equals(tL_error.text) && wsdVar.username.length() == 4) {
                ob2Var.h.setText(fj6.M0(2131743069, null));
                ane.X(ob2Var.h.getTextView(), yle.j7, null);
                ob2Var.o0 = false;
            }
            if (tL_error != null) {
                if ("USERNAME_PURCHASE_AVAILABLE".equals(tL_error.text)) {
                    int length = wsdVar.username.length();
                    jb2 jb2Var = ob2Var.h;
                    if (length == 4) {
                        jb2Var.setText(fj6.M0(2131743068, null));
                    } else {
                        jb2Var.setText(fj6.M0(2131743072, null));
                    }
                    ane.X(ob2Var.h.getTextView(), yle.z6, null);
                } else if ("CHANNELS_ADMIN_PUBLIC_TOO_MUCH".equals(tL_error.text)) {
                    ob2Var.g0 = false;
                    ob2Var.o0();
                }
                ob2Var.o0 = false;
            }
            ob2Var.h.setText(fj6.M0(2131748548, null));
            ob2Var.h.setTextColorByKey(yle.j7);
            ob2Var.o0 = false;
        }
    }

    private final void b() {
        uh2 uh2Var = (uh2) this.b;
        ArrayList arrayList = (ArrayList) this.c;
        sp6 sp6Var = (sp6) this.d;
        ArrayList arrayList2 = (ArrayList) this.e;
        ArrayList arrayList3 = (ArrayList) this.f;
        q5a q5aVar = uh2Var.h;
        vh2 vh2Var = uh2Var.H;
        if (vh2Var.r1) {
            uh2Var.s = false;
            uh2Var.d = arrayList;
            uh2Var.e = sp6Var;
            uh2Var.f = arrayList2;
            q5aVar.f(arrayList, null);
            if (!qe2.T(vh2Var.n)) {
                ArrayList arrayList4 = q5aVar.g;
                arrayList4.clear();
                arrayList4.addAll(arrayList3);
            }
            int i = uh2Var.r;
            uh2Var.f();
            if (uh2Var.r > i) {
                vh2Var.K0(i);
            }
            if (!q5aVar.e() && uh2Var.r == 0) {
                vh2Var.b.e(false, true);
            }
        }
    }

    private final void c() {
        oy2 oy2Var = (oy2) this.b;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) this.c;
        TLObject tLObject = (TLObject) this.d;
        ArrayList arrayList = (ArrayList) this.e;
        b2e b2eVar = (b2e) this.f;
        if (tL_error == null && (tLObject instanceof nfd)) {
            nfd nfdVar = (nfd) tLObject;
            ArrayList<juc> arrayList2 = nfdVar.sets;
            int size = arrayList2.size();
            int i = 0;
            while (i < size) {
                juc jucVar = arrayList2.get(i);
                i++;
                juc jucVar2 = jucVar;
                TLRPC.StickerSet stickerSet = jucVar2.set;
                if (!stickerSet.emojis && !stickerSet.masks) {
                    ?? tLObject2 = new TLObject();
                    tLObject2.id = jucVar2.set.id;
                    TLRPC.TL_messages_stickerSet o0 = zz6.e0(oy2Var.r).o0(tLObject2, true);
                    if (o0 == null || o0.documents.size() < 120) {
                        arrayList.add(jucVar2);
                    }
                }
            }
            if (nfdVar.sets.size() == b2eVar.limit) {
                b2eVar.offset_id = ((juc) h50.g(1, nfdVar.sets)).set.id;
                ConnectionsManager.getInstance(oy2Var.r).sendRequest(b2eVar, new dp0(oy2Var, arrayList, b2eVar, (byte) 20));
            }
        }
    }

    private final void d() {
        DictationAsr.b0((String) this.b, (boolean[]) this.c, (y0f) this.d, (cl2) this.e, (wp3) this.f);
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yh7.run():void");
    }

    public yh7(ax7 ax7Var, Object obj, Object obj2, Object obj3, TLRPC.TL_error tL_error, byte b) {
        this.a = b;
        this.b = ax7Var;
        this.d = obj;
        this.e = obj2;
        this.f = obj3;
        this.c = tL_error;
    }

    public yh7(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
        this.f = obj5;
    }

    public yh7(CameraController cameraController, CameraSession cameraSession, Runnable runnable, SurfaceTexture surfaceTexture, Runnable runnable2) {
        this.a = (byte) 12;
        this.b = cameraController;
        this.c = cameraSession;
        this.f = runnable;
        this.d = surfaceTexture;
        this.e = runnable2;
    }

    public yh7(TLObject tLObject, mk7 mk7Var, bw0 bw0Var, no0 no0Var, TLRPC.TL_error tL_error) {
        this.a = (byte) 4;
        this.d = tLObject;
        this.b = mk7Var;
        this.e = bw0Var;
        this.f = no0Var;
        this.c = tL_error;
    }

    public yh7(TLRPC.TL_error tL_error, ubf ubfVar, TLObject tLObject, mk7 mk7Var, ubf ubfVar2, byte b) {
        this.a = b;
        this.c = tL_error;
        this.d = ubfVar;
        this.e = tLObject;
        this.b = mk7Var;
        this.f = ubfVar2;
    }

    public yh7(e eVar, String str, TLRPC.TL_error tL_error, TLObject tLObject, TLMethod tLMethod, byte b) {
        this.a = b;
        this.b = eVar;
        this.d = str;
        this.c = tL_error;
        this.e = tLObject;
        this.f = tLMethod;
    }
}
