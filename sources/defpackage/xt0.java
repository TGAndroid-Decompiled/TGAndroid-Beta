package defpackage;

import android.os.Bundle;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.View;
import java.util.ArrayList;
import java.util.HashMap;
import org.json.JSONObject;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class xt0 implements View.OnClickListener {
    public final byte a = 0;
    public final long b;
    public final int c;
    public final KeyEvent.Callback d;
    public final Object e;
    public final Object f;
    public final Object h;

    public xt0(du0 du0Var, xcd xcdVar, p pVar, int i, long j, sv0 sv0Var) {
        this.d = du0Var;
        this.e = xcdVar;
        this.f = pVar;
        this.c = i;
        this.b = j;
        this.h = sv0Var;
    }

    @Override
    public final void onClick(View view) {
        sv0 sv0Var;
        byte b = this.a;
        int i = 0;
        Object obj = this.h;
        Object obj2 = this.f;
        Object obj3 = this.e;
        KeyEvent.Callback callback = this.d;
        switch (b) {
            case 0:
                final du0 du0Var = (du0) callback;
                final xcd xcdVar = (xcd) obj3;
                final p pVar = (p) obj2;
                sv0 sv0Var2 = (sv0) obj;
                final e T = LaunchActivity.T();
                if (T != null) {
                    du0Var.V1 = true;
                    Bundle bundle = new Bundle();
                    bundle.putBoolean("onlySelect", true);
                    bundle.putBoolean("canSelectTopics", true);
                    bundle.putInt("dialogsType", 1);
                    if (!xcdVar.peer_types.isEmpty()) {
                        bundle.putBoolean("allowGroups", false);
                        bundle.putBoolean("allowMegagroups", false);
                        bundle.putBoolean("allowLegacyGroups", false);
                        bundle.putBoolean("allowUsers", false);
                        bundle.putBoolean("allowChannels", false);
                        bundle.putBoolean("allowBots", false);
                        ArrayList<p1c> arrayList = xcdVar.peer_types;
                        int size = arrayList.size();
                        while (i < size) {
                            p1c p1cVar = arrayList.get(i);
                            int i2 = i + 1;
                            p1c p1cVar2 = p1cVar;
                            if (p1cVar2 == p1c.inlineQueryPeerTypePM) {
                                bundle.putBoolean("allowUsers", true);
                                sv0Var = sv0Var2;
                            } else {
                                sv0Var = sv0Var2;
                                if (p1cVar2 == p1c.inlineQueryPeerTypeBotPM) {
                                    bundle.putBoolean("allowBots", true);
                                } else if (p1cVar2 == p1c.inlineQueryPeerTypeBroadcast) {
                                    bundle.putBoolean("allowChannels", true);
                                } else if (p1cVar2 == p1c.inlineQueryPeerTypeChat) {
                                    bundle.putBoolean("allowLegacyGroups", true);
                                } else if (p1cVar2 == p1c.inlineQueryPeerTypeMegagroup) {
                                    bundle.putBoolean("allowMegagroups", true);
                                }
                            }
                            sv0Var2 = sv0Var;
                            i = i2;
                        }
                    }
                    bu0 bu0Var = new bu0(du0Var, bundle, pVar);
                    final int i3 = this.c;
                    final long j = this.b;
                    bu0Var.H2 = new tm3() {
                        @Override
                        public final boolean K() {
                            return false;
                        }

                        @Override
                        public final boolean t(zm3 zm3Var, ArrayList arrayList2, CharSequence charSequence, boolean z, boolean z2, int i4, int i5, uue uueVar) {
                            String str;
                            TLRPC.TL_forumTopic g;
                            TLRPC.Message message;
                            ArrayList arrayList3 = new ArrayList();
                            int size2 = arrayList2.size();
                            int i6 = 0;
                            while (true) {
                                str = null;
                                r5 = null;
                                r5 = null;
                                xa7 xa7Var = null;
                                if (i6 >= size2) {
                                    break;
                                }
                                Object obj4 = arrayList2.get(i6);
                                i6++;
                                wl7 wl7Var = (wl7) obj4;
                                long j2 = wl7Var.a;
                                long j3 = wl7Var.b;
                                if (!fj3.B(j2)) {
                                    int i7 = (j3 > 0L ? 1 : (j3 == 0L ? 0 : -1));
                                    int i8 = i3;
                                    if (i7 != 0 && (g = gj7.w1(i8).m4.g(-j2, j3)) != null && (message = g.topicStartMessage) != null) {
                                        xa7Var = new xa7(i8, message, false, false);
                                        xa7Var.p = true;
                                    }
                                    xa7 xa7Var2 = xa7Var;
                                    HashMap hashMap = new HashMap();
                                    xcd xcdVar2 = xcdVar;
                                    hashMap.put("query_id", String.valueOf(xcdVar2.query_id));
                                    hashMap.put("id", String.valueOf(xcdVar2.result.id));
                                    hashMap.put("bot", String.valueOf(j));
                                    vfa.R(i4, j2, 0L, 0L, j5.a(i8), null, xa7Var2, xa7Var2, null, xcdVar2.result, hashMap, null, T, z2);
                                    if (charSequence != null) {
                                        vfa.B(i8).q0(tfa.c(charSequence.toString(), j2, xa7Var2, xa7Var2, null, true, null, null, null, true, 0, 0, null, false));
                                    }
                                    arrayList3.add(Long.valueOf(j2));
                                }
                            }
                            du0 du0Var2 = du0.this;
                            if (!du0Var2.W1) {
                                du0Var2.W1 = true;
                                if (arrayList3.size() <= 0) {
                                    str = "USER_DECLINED";
                                }
                                pVar.a(str, arrayList3);
                            }
                            if (uueVar != null) {
                                uueVar.finishFragment();
                                zm3Var.removeSelfFromStack();
                                return true;
                            }
                            zm3Var.finishFragment();
                            return true;
                        }

                        @Override
                        public final boolean w(zm3 zm3Var) {
                            return false;
                        }
                    };
                    T.presentFragment(bu0Var);
                    du0Var.dismiss();
                    sv0Var2.run();
                    return;
                }
                return;
            default:
                zn6 zn6Var = (zn6) callback;
                String str = (String) obj3;
                String str2 = (String) obj2;
                String str3 = (String) obj;
                v61 v61Var = zn6Var.b;
                if (!v61Var.U) {
                    v61Var.setLoading(true);
                    ?? tLObject = new TLObject();
                    tLObject.currency = str;
                    tLObject.amount = this.b;
                    if (TextUtils.isEmpty(str2)) {
                        str2 = "";
                    }
                    tLObject.phone_code_hash = str2;
                    tLObject.phone_number = str3;
                    tLObject.premium_days = this.c;
                    ?? tLObject2 = new TLObject();
                    tLObject2.purpose = tLObject;
                    ?? tLMethod = new TLMethod();
                    tLMethod.invoice = tLObject2;
                    JSONObject u = ny0.u(null, false);
                    if (u != null) {
                        ?? tLObject3 = new TLObject();
                        tLMethod.theme_params = tLObject3;
                        tLObject3.data = u.toString();
                    }
                    zn6Var.w.getConnectionsManager().sendRequest(tLMethod, new me5(zn6Var, tLObject2, tLObject, (byte) 10), 74);
                    return;
                }
                return;
        }
    }

    public xt0(zn6 zn6Var, String str, long j, String str2, String str3, int i) {
        this.d = zn6Var;
        this.e = str;
        this.b = j;
        this.f = str2;
        this.h = str3;
        this.c = i;
    }
}
