package defpackage;

import android.app.Activity;
import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.concurrent.Executor;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;
import org.telegram.ui.TwoStepVerificationActivity;
public final class ym implements RequestDelegate {
    public final byte a;
    public final Object b;
    public final Object c;

    public ym(String str, ArrayList arrayList) {
        this.a = (byte) 4;
        this.c = arrayList;
        this.b = str;
    }

    @Override
    public final void run(TLObject tLObject, jxb jxbVar) {
        int i;
        int indexOf;
        switch (this.a) {
            case 0:
                an anVar = (an) this.b;
                ws7.f(anVar.e).d(new zm(anVar, (ArrayList) this.c, tLObject, (byte) 0));
                return;
            case 1:
                pm.h3(new ft6((e40) this.b, (bf) this.c, tLObject, (byte) 11));
                return;
            case 2:
                pm.h3(new ft6(tLObject, (gg7) this.b, (n6a) this.c));
                return;
            case 3:
                gg7 gg7Var = (gg7) this.b;
                i75 i75Var = (i75) this.c;
                if (tLObject instanceof fid) {
                    fid fidVar = (fid) tLObject;
                    gg7Var.o4(fidVar.users, false);
                    ArrayList arrayList = new ArrayList();
                    for (int i2 = 0; i2 < fidVar.users.size(); i2++) {
                        s8d s8dVar = fidVar.users.get(i2);
                        if (!s8dVar.self && !iif.z(s8dVar) && !iif.C(s8dVar.id)) {
                            arrayList.add(s8dVar);
                        }
                    }
                    pm.h3(new e20(i75Var, arrayList, (byte) 14));
                    return;
                }
                return;
            case 4:
                pm.h3(new ic7(tLObject, (ArrayList) this.c, (String) this.b, jxbVar, (byte) 12));
                return;
            case 5:
                pm.h3(new ft6((byte) 26, (gu0) this.b, (Context) this.c, tLObject));
                return;
            case 6:
                pm.h3(new ic7((fu0) this.b, tLObject, (String) this.c, jxbVar, (byte) 13));
                return;
            case 7:
                pm.h3(new ft6((byte) 27, (boolean[]) this.b, (wu0) this.c, tLObject));
                return;
            case 8:
                pm.h3(new zv0((x51) this.b, tLObject, (lnb) this.c, (byte) 7));
                return;
            case 9:
                pm.h3(new ic7((q91) this.b, jxbVar, tLObject, (Calendar) this.c, (byte) 19));
                return;
            case 10:
                mh1 mh1Var = (mh1) this.b;
                mh1Var.getClass();
                pm.h3(new zv0(mh1Var, tLObject, (bf) this.c, (byte) 18));
                return;
            case 11:
                pm.h3(new zv0((ri1) this.b, tLObject, (zue) this.c, (byte) 19));
                return;
            case 12:
                pm.h3(new zv0((gk1) this.b, tLObject, (Activity) this.c, (byte) 22));
                return;
            case 13:
                pm.h3(new zv0((wu1) this.b, tLObject, (s8d) this.c, (byte) 28));
                return;
            case 14:
                wu1 wu1Var = (wu1) this.b;
                afe afeVar = (afe) this.c;
                wu1Var.getClass();
                if (jxbVar == null) {
                    wu1Var.getMessagesController().d4((g8d) tLObject, false);
                    pm.h3(new xi1(wu1Var, afeVar, (byte) 11));
                    return;
                } else if (jxbVar.text != null) {
                    pm.h3(new xi1(wu1Var, jxbVar, (byte) 12));
                    return;
                } else {
                    return;
                }
            case 15:
                pm.h3(new ic7((wu1) this.b, tLObject, jxbVar, (wi7) this.c, (byte) 29));
                return;
            case 16:
                wu1 wu1Var2 = (wu1) this.b;
                TLObject tLObject2 = (TLObject) this.c;
                wu1Var2.getClass();
                if (tLObject instanceof pnd) {
                    pnd pndVar = (pnd) tLObject;
                    if (!pndVar.messages.isEmpty()) {
                        i = ((pnd) tLObject2).offset_id_offset - pndVar.offset_id_offset;
                    } else {
                        i = ((pnd) tLObject2).offset_id_offset;
                    }
                    pm.h3(new nm1(wu1Var2, i, (byte) 4));
                    return;
                }
                return;
            case 17:
                pm.h3(new qo1((gt1) this.b, tLObject, (z77) this.c, (byte) 3));
                return;
            case 18:
                pm.h3(new ay1((s12) this.b, (h12) this.c, (byte) 8));
                return;
            case 19:
                pm.h3(new ay1((s12) this.b, (mkb) this.c, (byte) 9));
                return;
            case 20:
                u92 u92Var = (u92) this.b;
                s1e s1eVar = (s1e) this.c;
                t8d t8dVar = u92Var.I0;
                if (t8dVar != null) {
                    t8dVar.about = s1eVar.about;
                    u92Var.getMessagesStorage().r2(u92Var.I0, false);
                }
                pm.h3(new n92(u92Var, (byte) 2));
                return;
            case 21:
                pm.h3(new ay1((wa2) this.b, (bf[]) this.c, (byte) 29));
                return;
            case 22:
                ce2 ce2Var = (ce2) this.b;
                ce2Var.getClass();
                pm.h3(new wo1(ce2Var, jxbVar, tLObject, (TwoStepVerificationActivity) this.c, (byte) 9));
                return;
            case 23:
                pm.h3(new qo1((ue2) this.b, tLObject, (zue) this.c, (byte) 20));
                return;
            case 24:
                pm.h3(new sa2((mg2) this.b, (uh7) this.c, (byte) 17));
                return;
            case 25:
                ConnectionsManager.lambda$sendRequestTyped$2((Executor) this.b, (rjf) this.c, tLObject, jxbVar);
                return;
            case 26:
                uv2 uv2Var = (uv2) this.b;
                us8 us8Var = (us8) this.c;
                if (jxbVar == null) {
                    uv2Var.d0.clear();
                    uv2Var.c0.clear();
                    uv2Var.q0 = 0;
                    uv2Var.s = false;
                    uv2Var.e = false;
                    uv2Var.h = false;
                    uv2Var.b = false;
                    uv2Var.r = false;
                    uv2Var.w = "";
                    pm.h3(new kv2(uv2Var, us8Var, (byte) 0));
                    return;
                }
                pm.h3(us8Var);
                return;
            case 27:
                uv2 uv2Var2 = (uv2) this.b;
                s8d s8dVar2 = (s8d) this.c;
                if (jxbVar == null) {
                    g8d g8dVar = (g8d) tLObject;
                    q9d q9dVar = s8dVar2.photo;
                    if (q9dVar != null && q9dVar.personal) {
                        for (int i3 = 0; i3 < g8dVar.users.size(); i3++) {
                            if (g8dVar.users.get(i3).id == s8dVar2.id) {
                                g8dVar.users.get(i3).photo = s8dVar2.photo;
                            }
                        }
                    }
                    uv2Var2.getMessagesController().d4(g8dVar, false);
                    for (int i4 = 0; i4 < g8dVar.users.size(); i4++) {
                        s8d s8dVar3 = g8dVar.users.get(i4);
                        if (s8dVar3.id == s8dVar2.id) {
                            Utilities.h.b(new kv2(uv2Var2, s8dVar3, (byte) 1));
                            ?? tLObject3 = new TLObject();
                            tLObject3.user_id = s8dVar3.id;
                            ArrayList arrayList2 = new ArrayList();
                            arrayList2.add(tLObject3);
                            uv2Var2.getMessagesStorage().i1(arrayList2, false);
                            if (!TextUtils.isEmpty(s8dVar3.phone)) {
                                uv2.m(0, s8dVar3.first_name, s8dVar3.last_name);
                                uv2Var2.getMessagesStorage().e(s8dVar3.phone, "");
                                rv2 rv2Var = (rv2) uv2Var2.d0.get(s8dVar3.phone);
                                if (rv2Var != null && (indexOf = rv2Var.g.indexOf(s8dVar3.phone)) != -1) {
                                    rv2Var.h.set(indexOf, 0);
                                }
                            }
                        }
                    }
                    pm.h3(new qo1(uv2Var2, g8dVar, s8dVar2, (byte) 29));
                    return;
                }
                return;
            case 28:
                uv2 uv2Var3 = (uv2) this.b;
                SharedPreferences.Editor editor = (SharedPreferences.Editor) this.c;
                if (tLObject instanceof Vector) {
                    pm.h3(new ov2(uv2Var3, editor, (Vector) tLObject, (byte) 0));
                    return;
                }
                return;
            default:
                pm.h3(new ov2((by3) this.b, tLObject, (z77) this.c, (byte) 18));
                return;
        }
    }

    public ym(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }
}
