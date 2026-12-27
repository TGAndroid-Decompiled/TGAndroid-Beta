package defpackage;

import android.graphics.Typeface;
import android.text.TextUtils;
import android.util.LruCache;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLRPC;
public final class yfe {
    public final int a;
    public final LruCache b = new LruCache(100);
    public final HashMap c = new HashMap();

    public yfe(int i) {
        this.a = i;
    }

    public final uud a(String str, String str2, qhe qheVar) {
        TLMethod<?> tLMethod;
        if (TextUtils.isEmpty(str2)) {
            LruCache lruCache = this.b;
            xfe xfeVar = (xfe) lruCache.get(str);
            if (xfeVar != null) {
                long j = xfeVar.a;
                if (System.currentTimeMillis() - xfeVar.b < 3600000) {
                    qheVar.a(Long.valueOf(j));
                    mk4.b("resolve username from cache " + str + " " + j);
                    return null;
                }
                lruCache.remove(str);
            }
        }
        HashMap hashMap = this.c;
        ArrayList arrayList = (ArrayList) hashMap.get(str);
        if (arrayList != null) {
            arrayList.add(qheVar);
            return null;
        }
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(qheVar);
        hashMap.put(str, arrayList2);
        Typeface typeface = an.a;
        try {
            Double.parseDouble(str);
            ?? tLMethod2 = new TLMethod();
            tLMethod2.phone = str;
            tLMethod = tLMethod2;
        } catch (NumberFormatException unused) {
            ?? tLMethod3 = new TLMethod();
            tLMethod3.username = str;
            if (!TextUtils.isEmpty(str2)) {
                tLMethod3.referer = str2;
            }
            tLMethod = tLMethod3;
        }
        return new uud(this, str, ConnectionsManager.getInstance(this.a).sendRequest(tLMethod, new x3b(this, str, (byte) 26)), (byte) 4);
    }

    public final void b(TLRPC.User user, TLRPC.User user2) {
        String str;
        if (user != null && user2 != null && (str = user.username) != null && !TextUtils.equals(str, user2.username)) {
            String str2 = user.username;
            LruCache lruCache = this.b;
            lruCache.remove(str2);
            String str3 = user2.username;
            if (str3 != null) {
                lruCache.put(str3, new xfe(user2.id));
            }
        }
    }
}
