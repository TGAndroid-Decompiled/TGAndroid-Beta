package defpackage;

import android.content.SharedPreferences;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.messenger.a;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class xi5 {
    public static volatile xi5[] g = new xi5[4];
    public static final Object[] h = new Object[4];
    public final int a;
    public final wi5 b;
    public final wi5 c;
    public final wi5 d;
    public final SharedPreferences e;
    public final ArrayList f;

    static {
        for (int i = 0; i < 4; i++) {
            h[i] = new Object();
        }
    }

    public xi5(int i) {
        ArrayList arrayList = new ArrayList();
        this.f = arrayList;
        this.a = i;
        this.b = new wi5(i);
        this.c = new wi5(i);
        this.d = new wi5(i);
        SharedPreferences sharedPreferences = a.b.getSharedPreferences("hashtag_search_history" + i, 0);
        this.e = sharedPreferences;
        int i2 = sharedPreferences.getInt("count", 0);
        arrayList.clear();
        arrayList.ensureCapacity(i2);
        for (int i3 = 0; i3 < i2; i3++) {
            String string = sharedPreferences.getString("e_" + i3, "");
            if (!string.startsWith("#") && !string.startsWith("$")) {
                string = "#".concat(string);
            }
            arrayList.add(string);
        }
    }

    public static xi5 a(int i) {
        xi5 xi5Var;
        xi5 xi5Var2 = g[i];
        if (xi5Var2 == null) {
            synchronized (h[i]) {
                xi5Var = g[i];
                if (xi5Var == null) {
                    xi5[] xi5VarArr = g;
                    xi5 xi5Var3 = new xi5(i);
                    xi5VarArr[i] = xi5Var3;
                    xi5Var = xi5Var3;
                }
            }
            return xi5Var;
        }
        return xi5Var2;
    }

    public final wi5 b(int i) {
        if (i == 1) {
            return this.b;
        }
        if (i == 2) {
            return this.c;
        }
        if (i == 3) {
            return this.d;
        }
        el4.i("Unknown search type");
        return null;
    }

    public final void c(String str) {
        if (str.startsWith("#") || str.startsWith("$")) {
            ArrayList arrayList = this.f;
            int indexOf = arrayList.indexOf(str);
            if (indexOf != -1) {
                if (indexOf == 0) {
                    return;
                }
                arrayList.remove(indexOf);
            }
            arrayList.add(0, str);
            if (arrayList.size() >= 100) {
                arrayList.subList(99, arrayList.size()).clear();
            }
            d();
        }
    }

    public final void d() {
        SharedPreferences.Editor edit = this.e.edit();
        edit.clear();
        ArrayList arrayList = this.f;
        edit.putInt("count", arrayList.size());
        for (int i = 0; i < arrayList.size(); i++) {
            edit.putString(dn9.k(i, "e_"), (String) arrayList.get(i));
        }
        edit.apply();
    }

    public final void e(final int i, final int i2, final int i3, String str) {
        final String str2;
        String str3;
        final String str4;
        final xi5 xi5Var;
        TLRPC.TL_channels_searchPosts tL_channels_searchPosts;
        final wi5 b = b(i2);
        String str5 = b.k;
        if (str5 != null || str != null) {
            if (str != null) {
                if (!str.isEmpty()) {
                    if (!TextUtils.equals(str, b.k)) {
                        b.a();
                    } else if (b.f) {
                        return;
                    }
                    str2 = str;
                } else {
                    return;
                }
            } else {
                str2 = str5;
            }
            b.k = str2;
            int indexOf = str2.indexOf(64);
            TLObject tLObject = null;
            if (indexOf >= 0) {
                String substring = str2.substring(indexOf + 1);
                str3 = str2.substring(0, indexOf);
                str4 = substring;
            } else {
                str3 = str2;
                str4 = null;
            }
            b.f = true;
            boolean isEmpty = TextUtils.isEmpty(str4);
            int i4 = this.a;
            if (!isEmpty) {
                TLObject c2 = zg7.s1(i4).c2(str4);
                if (c2 == null) {
                    jhc a = zg7.s1(i4).a2().a(str4, null, new qic() {
                        @Override
                        public final void a(Object obj) {
                            Long l = (Long) obj;
                            xi5 xi5Var2 = xi5.this;
                            int i5 = xi5Var2.a;
                            wi5 wi5Var = b;
                            String str6 = wi5Var.k;
                            String str7 = str2;
                            if (TextUtils.equals(str6, str7)) {
                                TLObject c22 = zg7.s1(i5).c2(str4);
                                int i6 = i;
                                if (c22 == null) {
                                    if (r5[0] == wi5Var.e) {
                                        wi5Var.e = null;
                                        wi5Var.f = false;
                                        wi5Var.n = true;
                                        wi5Var.m = 0;
                                        es7.f(i5).k(es7.I0, Integer.valueOf(i6), Integer.valueOf(wi5Var.m), Boolean.valueOf(wi5Var.n), Integer.valueOf(wi5Var.b()), Integer.valueOf(wi5Var.l), 0);
                                        return;
                                    }
                                    return;
                                }
                                xi5Var2.e(i6, i2, i3, str7);
                            }
                        }
                    });
                    b.e = a;
                    final Runnable[] runnableArr = {a};
                    return;
                }
                xi5Var = this;
                tLObject = c2;
            } else {
                xi5Var = this;
            }
            if (i2 == 1) {
                TLRPC.TL_messages_searchGlobal tL_messages_searchGlobal = new TLRPC.TL_messages_searchGlobal();
                tL_messages_searchGlobal.limit = 21;
                tL_messages_searchGlobal.q = str2;
                tL_messages_searchGlobal.filter = new TLRPC.TL_inputMessagesFilterEmpty();
                tL_messages_searchGlobal.offset_peer = new TLRPC.TL_inputPeerEmpty();
                tL_channels_searchPosts = tL_messages_searchGlobal;
                if (b.i != null) {
                    tL_messages_searchGlobal.offset_rate = b.g;
                    tL_messages_searchGlobal.offset_id = b.h;
                    tL_messages_searchGlobal.offset_peer = zg7.s1(i4).m1(b.i);
                    tL_channels_searchPosts = tL_messages_searchGlobal;
                }
            } else if (tLObject != null) {
                TLRPC.TL_messages_search tL_messages_search = new TLRPC.TL_messages_search();
                tL_messages_search.filter = new TLRPC.TL_inputMessagesFilterEmpty();
                tL_messages_search.peer = zg7.k1(tLObject);
                tL_messages_search.q = str3;
                tL_messages_search.limit = 21;
                int i5 = b.h;
                tL_channels_searchPosts = tL_messages_search;
                if (i5 != 0) {
                    tL_messages_search.offset_id = i5;
                    tL_channels_searchPosts = tL_messages_search;
                }
            } else {
                TLRPC.TL_channels_searchPosts tL_channels_searchPosts2 = new TLRPC.TL_channels_searchPosts();
                tL_channels_searchPosts2.flags |= 1;
                tL_channels_searchPosts2.hashtag = str2;
                tL_channels_searchPosts2.limit = 21;
                tL_channels_searchPosts2.offset_peer = new TLRPC.TL_inputPeerEmpty();
                tL_channels_searchPosts = tL_channels_searchPosts2;
                if (b.i != null) {
                    tL_channels_searchPosts2.offset_rate = b.g;
                    tL_channels_searchPosts2.offset_id = b.h;
                    tL_channels_searchPosts2.offset_peer = zg7.s1(i4).m1(b.i);
                    tL_channels_searchPosts = tL_channels_searchPosts2;
                }
            }
            int sendRequest = ConnectionsManager.getInstance(i4).sendRequest(tL_channels_searchPosts, new RequestDelegate() {
                @Override
                public final void run(TLObject tLObject2, TLRPC.TL_error tL_error) {
                    if (tLObject2 instanceof TLRPC.messages_Messages) {
                        final TLRPC.messages_Messages messages_messages = (TLRPC.messages_Messages) tLObject2;
                        final ArrayList arrayList = new ArrayList();
                        ArrayList<TLRPC.Message> arrayList2 = messages_messages.messages;
                        int size = arrayList2.size();
                        int i6 = 0;
                        while (true) {
                            final xi5 xi5Var2 = xi5.this;
                            if (i6 < size) {
                                TLRPC.Message message = arrayList2.get(i6);
                                i6++;
                                t87 t87Var = new t87(xi5Var2.a, message, null, null, null, null, null, true, true, 0L, false, false, false, i2);
                                if (t87Var.z2()) {
                                    t87Var.S2 = true;
                                }
                                t87Var.K5(str2, false);
                                arrayList.add(t87Var);
                            } else {
                                final int[] iArr = r4;
                                final wi5 wi5Var = b;
                                final int i7 = i;
                                final int i8 = i3;
                                ol.d3(new Runnable() {
                                    @Override
                                    public final void run() {
                                        boolean z;
                                        int i9 = xi5.this.a;
                                        int i10 = iArr[0];
                                        wi5 wi5Var2 = wi5Var;
                                        int i11 = wi5Var2.d;
                                        HashMap hashMap = wi5Var2.b;
                                        if (i10 == i11) {
                                            wi5Var2.d = -1;
                                            wi5Var2.f = false;
                                            TLRPC.messages_Messages messages_messages2 = messages_messages;
                                            wi5Var2.g = messages_messages2.next_rate;
                                            ArrayList arrayList3 = arrayList;
                                            int size2 = arrayList3.size();
                                            int i12 = 0;
                                            while (i12 < size2) {
                                                Object obj = arrayList3.get(i12);
                                                i12++;
                                                t87 t87Var2 = (t87) obj;
                                                vi5 vi5Var = new vi5(t87Var2.k);
                                                Integer num = (Integer) hashMap.get(vi5Var);
                                                if (num == null) {
                                                    int i13 = wi5Var2.j;
                                                    wi5Var2.j = i13 - 1;
                                                    num = Integer.valueOf(i13);
                                                    hashMap.put(vi5Var, num);
                                                    wi5Var2.a.add(t87Var2);
                                                }
                                                TLRPC.Message message2 = t87Var2.k;
                                                message2.realId = message2.id;
                                                message2.id = num.intValue();
                                            }
                                            if (!messages_messages2.messages.isEmpty()) {
                                                TLRPC.Message message3 = (TLRPC.Message) z00.g(1, messages_messages2.messages);
                                                wi5Var2.h = message3.realId;
                                                wi5Var2.i = message3.peer_id;
                                            }
                                            pj7.a0(i9).n1(messages_messages2.users, messages_messages2.chats, true, true);
                                            zg7.s1(i9).i4(messages_messages2.users, false);
                                            zg7.s1(i9).b4(messages_messages2.chats, false);
                                            if (messages_messages2.messages.size() < 21) {
                                                z = true;
                                            } else {
                                                z = false;
                                            }
                                            wi5Var2.n = z;
                                            wi5Var2.m = Math.max(messages_messages2.count, messages_messages2.messages.size());
                                            es7 f = es7.f(i9);
                                            Integer valueOf = Integer.valueOf(arrayList3.size());
                                            int i14 = i7;
                                            f.k(es7.C, 0L, valueOf, arrayList3, Boolean.FALSE, 0, 0, 0, 0, 2, Boolean.TRUE, Integer.valueOf(i14), Integer.valueOf(i8), 0, 0, 7);
                                            es7.f(i9).k(es7.I0, Integer.valueOf(i14), Integer.valueOf(wi5Var2.m), Boolean.valueOf(wi5Var2.n), Integer.valueOf(wi5Var2.b()), Integer.valueOf(wi5Var2.l), 0);
                                        }
                                    }
                                });
                                return;
                            }
                        }
                    }
                }
            });
            b.d = sendRequest;
            final int[] iArr = {sendRequest};
        }
    }
}
