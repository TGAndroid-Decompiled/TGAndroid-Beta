package defpackage;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.text.TextUtils;
import android.util.Pair;
import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.web.a;
public final class x6g {
    public static final HashMap e = new HashMap();
    public static HashMap f;
    public String a;
    public sca b;
    public edd c;
    public final HashMap d = new HashMap();

    public static void a(urc urcVar) {
        ssc sscVar;
        String str;
        if (urcVar != null) {
            urc urcVar2 = urcVar.text;
            if (urcVar2 != null) {
                a(urcVar2);
            } else if (!urcVar.texts.isEmpty()) {
                a((urc) c50.g(1, urcVar.texts));
            } else if ((urcVar instanceof ssc) && (str = (sscVar = (ssc) urcVar).text_plain) != null && !str.endsWith(" ")) {
                sscVar.text_plain += ' ';
            }
        }
    }

    public static void b(urc urcVar) {
        if (urcVar != null) {
            urc urcVar2 = urcVar.text;
            if (urcVar2 != null) {
                b(urcVar2);
            } else if (!urcVar.texts.isEmpty()) {
                b((urc) c50.g(1, urcVar.texts));
            } else if (urcVar instanceof ssc) {
                StringBuilder sb = new StringBuilder();
                ssc sscVar = (ssc) urcVar;
                sb.append(sscVar.text_plain);
                sb.append('\n');
                sscVar.text_plain = sb.toString();
            }
        }
    }

    public static urc c(urc urcVar, JSONObject jSONObject) {
        String optString = jSONObject.optString("id");
        if (TextUtils.isEmpty(optString)) {
            return urcVar;
        }
        ?? urcVar2 = new urc();
        urcVar2.text = urcVar;
        urcVar2.name = optString;
        return urcVar2;
    }

    public static urc d(urc urcVar, String str, String str2) {
        zsc zscVar;
        String str3;
        if (urcVar == null) {
            return urcVar;
        }
        if (urcVar instanceof dsc) {
            dsc dscVar = (dsc) urcVar;
            urc urcVar2 = new urc();
            for (int i = 0; i < dscVar.texts.size(); i++) {
                urc d = d(dscVar.texts.get(i), str, str2);
                if (d != null) {
                    urcVar2.texts.add(d);
                }
            }
            return urcVar2;
        } else if ((urcVar instanceof zsc) && (str3 = (zscVar = (zsc) urcVar).url) != null) {
            String lowerCase = str3.toLowerCase();
            if (!lowerCase.equals("#" + str2)) {
                String lowerCase2 = zscVar.url.toLowerCase();
                if (!TextUtils.equals(lowerCase2, str + "#" + str2)) {
                    return urcVar;
                }
            }
            return null;
        } else {
            return urcVar;
        }
    }

    public static an1 e(sw0 sw0Var, yjf yjfVar) {
        uze uzeVar;
        boolean[] zArr = {false};
        x6g x6gVar = new x6g();
        x6gVar.a = sw0Var.getUrl();
        if (!n21.a) {
            uzeVar = null;
        } else {
            uzeVar = new uze("WebInstantView");
        }
        a aVar = new a(uze.d(uzeVar, "getHTML"), zArr, uzeVar, x6gVar, yjfVar);
        System.currentTimeMillis();
        sw0Var.evaluateJavascript(pm.z2(null, 2131624130).replace("$OPEN$", "true"), new q6g(x6gVar, sw0Var, new File(pm.F0(), "archive.mht"), aVar, (byte) 0));
        return new an1(zArr, (byte) 9);
    }

    public static boolean f(JSONArray jSONArray) {
        List asList = Arrays.asList("b", "strong", "span", "img", "i", "s", "a", "code", "mark", "sub", "sup");
        for (int i = 0; i < jSONArray.length(); i++) {
            Object obj = jSONArray.get(i);
            if (!(obj instanceof String)) {
                if (obj instanceof JSONObject) {
                    JSONObject jSONObject = (JSONObject) obj;
                    String optString = jSONObject.optString("tag");
                    if (!asList.contains(optString)) {
                        if ("div".equalsIgnoreCase(optString) || "span".equalsIgnoreCase(optString)) {
                            f(jSONObject.optJSONArray("content"));
                        }
                    }
                }
                return false;
            }
        }
        return true;
    }

    public static void g(w6g w6gVar, ImageReceiver imageReceiver, Runnable runnable) {
        x6g x6gVar;
        pm6 pm6Var;
        String str;
        Bitmap decodeStream;
        if (w6gVar != null && (x6gVar = w6gVar.a) != null) {
            HashMap hashMap = x6gVar.d;
            try {
                if (x6gVar.b != null) {
                    Iterator it = w6gVar.c.iterator();
                    pm6Var = null;
                    while (it.hasNext()) {
                        pm6Var = (pm6) ((HashMap) x6gVar.b.d).get((String) it.next());
                        if (pm6Var != null) {
                            break;
                        }
                    }
                } else {
                    pm6Var = null;
                }
                if (pm6Var != null) {
                    qm6 qm6Var = (qm6) pm6Var.a.get("content-type");
                    if (qm6Var == null) {
                        str = null;
                    } else {
                        str = qm6Var.a;
                    }
                    boolean contains = str.contains("svg");
                    int i = w6gVar.d;
                    if (contains) {
                        if (i > 0 && w6gVar.e > 0) {
                            decodeStream = jjb.f(pm6Var.a(), pm.M(w6gVar.d), pm.M(w6gVar.e));
                        } else {
                            return;
                        }
                    } else {
                        if (i <= 0 || w6gVar.e <= 0) {
                            BitmapFactory.Options options = new BitmapFactory.Options();
                            options.inJustDecodeBounds = true;
                            BitmapFactory.decodeStream(pm6Var.a(), null, options);
                            int i2 = w6gVar.d;
                            int i3 = w6gVar.e;
                            if (i2 == 0) {
                                int i4 = options.outWidth;
                                if (i3 == 0) {
                                    w6gVar.d = i4;
                                    w6gVar.e = options.outHeight;
                                } else {
                                    w6gVar.d = (int) ((i4 / options.outHeight) * i3);
                                }
                            } else if (i3 == 0) {
                                w6gVar.e = (int) ((options.outHeight / options.outWidth) * i2);
                            }
                            runnable.run();
                        }
                        decodeStream = BitmapFactory.decodeStream(pm6Var.a());
                    }
                    imageReceiver.d0(decodeStream);
                } else if (hashMap.containsKey(w6gVar.b)) {
                    imageReceiver.d0((Bitmap) hashMap.get(w6gVar.b));
                } else {
                    HashMap hashMap2 = f;
                    if (hashMap2 == null) {
                        hashMap2 = new HashMap();
                        f = hashMap2;
                    }
                    ArrayList arrayList = (ArrayList) hashMap2.get(w6gVar.b);
                    if (arrayList != null) {
                        for (int i5 = 0; i5 < arrayList.size(); i5++) {
                            if (((Pair) arrayList.get(i5)).first == imageReceiver) {
                                return;
                            }
                        }
                        arrayList.add(new Pair(imageReceiver, runnable));
                        return;
                    }
                    f.put(w6gVar.b, new ArrayList());
                    new zl5(new b2g(x6gVar, w6gVar, (byte) 5)).execute(w6gVar.b);
                }
            } catch (Exception e2) {
                qe4.g(e2, true);
            }
        }
    }

    public static ssc m(String str) {
        ?? urcVar = new urc();
        urcVar.text_plain = str;
        return urcVar;
    }

    public static void o(tcd tcdVar) {
        vjc vjcVar;
        ArrayList<TLRPC.Photo> arrayList;
        HashMap hashMap = e;
        x6g x6gVar = (x6g) hashMap.remove(tcdVar);
        if (x6gVar != null) {
            hashMap.remove(x6gVar.c);
            HashMap hashMap2 = x6gVar.d;
            for (Map.Entry entry : hashMap2.entrySet()) {
                pm.A2((Bitmap) entry.getValue());
            }
            hashMap2.clear();
            edd eddVar = x6gVar.c;
            if (eddVar != null && (vjcVar = eddVar.cached_page) != null && (arrayList = vjcVar.photos) != null) {
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    TLRPC.Photo photo = arrayList.get(i);
                    i++;
                    TLRPC.Photo photo2 = photo;
                    if (photo2 instanceof w6g) {
                        w6g w6gVar = (w6g) photo2;
                        HashMap hashMap3 = f;
                        if (hashMap3 != null) {
                            hashMap3.remove(w6gVar.b);
                        }
                    }
                }
            }
        }
    }

    public static urc p(urc urcVar) {
        ssc sscVar;
        String str;
        if (urcVar == null) {
            return urcVar;
        }
        urc urcVar2 = urcVar.text;
        if (urcVar2 != null) {
            p(urcVar2);
            return urcVar;
        }
        int size = urcVar.texts.size();
        ArrayList<urc> arrayList = urcVar.texts;
        if (size == 1) {
            p(arrayList.get(0));
            return urcVar;
        } else if (!arrayList.isEmpty()) {
            r(urcVar.texts.get(0));
            q((urc) c50.g(1, urcVar.texts));
            return urcVar;
        } else {
            if ((urcVar instanceof ssc) && (str = (sscVar = (ssc) urcVar).text_plain) != null) {
                sscVar.text_plain = str.trim();
            }
            return urcVar;
        }
    }

    public static void q(urc urcVar) {
        ssc sscVar;
        String str;
        if (urcVar != null) {
            urc urcVar2 = urcVar.text;
            if (urcVar2 != null) {
                q(urcVar2);
            } else if (!urcVar.texts.isEmpty()) {
                q((urc) c50.g(1, urcVar.texts));
            } else if ((urcVar instanceof ssc) && (str = (sscVar = (ssc) urcVar).text_plain) != null) {
                sscVar.text_plain = str.replaceAll("\\s+$", "");
            }
        }
    }

    public static void r(urc urcVar) {
        ssc sscVar;
        String str;
        if (urcVar != null) {
            urc urcVar2 = urcVar.text;
            if (urcVar2 != null) {
                r(urcVar2);
            } else if (!urcVar.texts.isEmpty()) {
                r(urcVar.texts.get(0));
            } else if ((urcVar instanceof ssc) && (str = (sscVar = (ssc) urcVar).text_plain) != null) {
                sscVar.text_plain = str.replaceAll("^\\s+", "");
            }
        }
    }

    public final jlc h(JSONObject jSONObject, mmc mmcVar) {
        ?? tLObject = new TLObject();
        tLObject.caption = new TLObject();
        String optString = jSONObject.optString("alt");
        if (optString != null) {
            tLObject.caption.text = p(m(optString));
            tLObject.caption.credit = p(m(""));
        }
        String optString2 = jSONObject.optString("src");
        if (optString2 == null) {
            return null;
        }
        w6g w6gVar = new w6g();
        w6gVar.a = this;
        w6gVar.id = (-1) - mmcVar.photos.size();
        w6gVar.b = optString2;
        w6gVar.c.add(optString2);
        try {
            w6gVar.d = Integer.parseInt(jSONObject.optString("width"));
        } catch (Exception unused) {
        }
        try {
            w6gVar.e = Integer.parseInt(jSONObject.optString("height"));
        } catch (Exception unused2) {
        }
        int i = w6gVar.d;
        if (i == 0) {
            i = w6gVar.e;
            w6gVar.d = i;
        }
        if (w6gVar.e == 0) {
            w6gVar.e = i;
        }
        tLObject.photo_id = w6gVar.id;
        tLObject.url = optString2;
        mmcVar.photos.add(w6gVar);
        return tLObject;
    }

    public final edd i(String str, JSONObject jSONObject) {
        ?? tcdVar = new tcd();
        tcdVar.id = 0L;
        tcdVar.url = str;
        tcdVar.display_url = str;
        String string = jSONObject.getString("siteName");
        if (string != null && !"null".equals(string)) {
            tcdVar.flags |= 2;
            tcdVar.site_name = string;
        }
        String optString = jSONObject.optString("title");
        if (optString != null && !"null".equals(optString)) {
            tcdVar.flags |= 4;
            tcdVar.title = optString;
        }
        String optString2 = jSONObject.optString("byline");
        if (optString2 != null && !"null".equals(optString2) && !"by".equalsIgnoreCase(optString2)) {
            tcdVar.flags |= 256;
            tcdVar.author = optString2;
        }
        String optString3 = jSONObject.optString("excerpt");
        if (optString3 != null && !"null".equals(optString3)) {
            tcdVar.flags |= 8;
            tcdVar.description = optString3;
        }
        JSONArray optJSONArray = jSONObject.optJSONArray("content");
        if (optJSONArray != null && !"null".equals(optJSONArray)) {
            tcdVar.flags |= 1024;
            String optString4 = jSONObject.optString("title");
            if ("null".equals(optString4)) {
                optString4 = null;
            }
            "null".equals(jSONObject.optString("publishedTime"));
            JSONArray optJSONArray2 = jSONObject.optJSONArray("content");
            ?? vjcVar = new vjc();
            vjcVar.web = true;
            vjcVar.url = str;
            vjcVar.blocks.addAll(j(optJSONArray2, vjcVar));
            if (vjcVar.blocks.isEmpty() || !(vjcVar.blocks.get(0) instanceof vkc)) {
                ?? tLObject = new TLObject();
                tLObject.text = p(m(optString4));
                vjcVar.blocks.add(0, tLObject);
            }
            tcdVar.cached_page = vjcVar;
        }
        return tcdVar;
    }

    public final ArrayList j(JSONArray jSONArray, mmc mmcVar) {
        w6g w6gVar;
        jlc jlcVar;
        ?? dlcVar;
        mkc mkcVar;
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < jSONArray.length(); i++) {
            Object obj = jSONArray.get(i);
            if (obj instanceof String) {
                ?? tLObject = new TLObject();
                tLObject.text = m((String) obj);
                arrayList.add(tLObject);
            } else if (obj instanceof JSONObject) {
                JSONObject jSONObject = (JSONObject) obj;
                String optString = jSONObject.optString("tag");
                JSONArray optJSONArray = jSONObject.optJSONArray("content");
                optString.getClass();
                char c = 65535;
                switch (optString.hashCode()) {
                    case -1274639644:
                        if (optString.equals("figure")) {
                            c = 0;
                            break;
                        }
                        break;
                    case -891980137:
                        if (optString.equals("strong")) {
                            c = 1;
                            break;
                        }
                        break;
                    case -577741570:
                        if (optString.equals("picture")) {
                            c = 2;
                            break;
                        }
                        break;
                    case 97:
                        if (optString.equals("a")) {
                            c = 3;
                            break;
                        }
                        break;
                    case 98:
                        if (optString.equals("b")) {
                            c = 4;
                            break;
                        }
                        break;
                    case 105:
                        if (optString.equals("i")) {
                            c = 5;
                            break;
                        }
                        break;
                    case 112:
                        if (optString.equals("p")) {
                            c = 6;
                            break;
                        }
                        break;
                    case 115:
                        if (optString.equals("s")) {
                            c = 7;
                            break;
                        }
                        break;
                    case 3273:
                        if (optString.equals("h1")) {
                            c = '\b';
                            break;
                        }
                        break;
                    case 3274:
                        if (optString.equals("h2")) {
                            c = '\t';
                            break;
                        }
                        break;
                    case 3275:
                        if (optString.equals("h3")) {
                            c = '\n';
                            break;
                        }
                        break;
                    case 3276:
                        if (optString.equals("h4")) {
                            c = 11;
                            break;
                        }
                        break;
                    case 3277:
                        if (optString.equals("h5")) {
                            c = '\f';
                            break;
                        }
                        break;
                    case 3278:
                        if (optString.equals("h6")) {
                            c = '\r';
                            break;
                        }
                        break;
                    case 3338:
                        if (optString.equals("hr")) {
                            c = 14;
                            break;
                        }
                        break;
                    case 3549:
                        if (optString.equals("ol")) {
                            c = 15;
                            break;
                        }
                        break;
                    case 3735:
                        if (optString.equals("ul")) {
                            c = 16;
                            break;
                        }
                        break;
                    case 104387:
                        if (optString.equals("img")) {
                            c = 17;
                            break;
                        }
                        break;
                    case 111267:
                        if (optString.equals("pre")) {
                            c = 18;
                            break;
                        }
                        break;
                    case 114240:
                        if (optString.equals("sub")) {
                            c = 19;
                            break;
                        }
                        break;
                    case 114254:
                        if (optString.equals("sup")) {
                            c = 20;
                            break;
                        }
                        break;
                    case 3059181:
                        if (optString.equals("code")) {
                            c = 21;
                            break;
                        }
                        break;
                    case 3344077:
                        if (optString.equals("mark")) {
                            c = 22;
                            break;
                        }
                        break;
                    case 3536714:
                        if (optString.equals("span")) {
                            c = 23;
                            break;
                        }
                        break;
                    case 110115790:
                        if (optString.equals("table")) {
                            c = 24;
                            break;
                        }
                        break;
                    case 1303202319:
                        if (optString.equals("blockquote")) {
                            c = 25;
                            break;
                        }
                        break;
                    case 1557721666:
                        if (optString.equals("details")) {
                            c = 26;
                            break;
                        }
                        break;
                }
                String str = "";
                switch (c) {
                    case 0:
                    case 2:
                        JSONArray optJSONArray2 = jSONObject.optJSONArray("content");
                        ArrayList arrayList2 = new ArrayList();
                        jlc jlcVar2 = null;
                        urc urcVar = null;
                        for (int i2 = 0; i2 < optJSONArray2.length(); i2++) {
                            Object obj2 = optJSONArray2.get(i2);
                            if (obj2 instanceof JSONObject) {
                                JSONObject jSONObject2 = (JSONObject) obj2;
                                String optString2 = jSONObject2.optString("tag");
                                if (!"figurecaption".equalsIgnoreCase(optString2) && !"caption".equalsIgnoreCase(optString2)) {
                                    if ("img".equalsIgnoreCase(optString2)) {
                                        jlcVar2 = h(jSONObject2, mmcVar);
                                    } else if ("source".equalsIgnoreCase(optString2)) {
                                        String optString3 = jSONObject2.optString("src");
                                        if (!TextUtils.isEmpty(optString3)) {
                                            arrayList2.add(optString3);
                                        } else {
                                            String optString4 = jSONObject2.optString("srcset");
                                            if (!TextUtils.isEmpty(optString4)) {
                                                for (String str2 : optString4.split(",")) {
                                                    arrayList2.add(str2.trim().split(" ")[0].trim());
                                                }
                                            }
                                        }
                                    }
                                } else {
                                    urcVar = p(l(jSONObject2, mmcVar));
                                }
                            }
                        }
                        if (jlcVar2 == null) {
                            jlcVar = null;
                        } else {
                            if (urcVar != null) {
                                ?? tLObject2 = new TLObject();
                                jlcVar2.caption = tLObject2;
                                tLObject2.text = urcVar;
                                tLObject2.credit = new urc();
                            }
                            int i3 = 0;
                            while (true) {
                                if (i3 < mmcVar.photos.size()) {
                                    if ((mmcVar.photos.get(i3) instanceof w6g) && mmcVar.photos.get(i3).id == jlcVar2.photo_id) {
                                        w6gVar = (w6g) mmcVar.photos.get(i3);
                                    } else {
                                        i3++;
                                    }
                                } else {
                                    w6gVar = null;
                                }
                            }
                            if (w6gVar != null) {
                                w6gVar.c.addAll(arrayList2);
                            }
                            jlcVar = jlcVar2;
                        }
                        if (jlcVar == null) {
                            break;
                        } else {
                            arrayList.add(jlcVar);
                            continue;
                        }
                    case 1:
                    case 3:
                    case 4:
                    case 5:
                    case 7:
                    case 19:
                    case 20:
                    case 21:
                    case 22:
                    case 23:
                        JSONArray jSONArray2 = new JSONArray();
                        jSONArray2.put(jSONObject);
                        ?? tLObject3 = new TLObject();
                        tLObject3.text = k(jSONArray2, mmcVar);
                        arrayList.add(tLObject3);
                        continue;
                    case 6:
                        ?? tLObject4 = new TLObject();
                        tLObject4.text = p(l(jSONObject, mmcVar));
                        arrayList.add(tLObject4);
                        continue;
                    case '\b':
                        ?? tLObject5 = new TLObject();
                        tLObject5.text = p(l(jSONObject, mmcVar));
                        arrayList.add(tLObject5);
                        continue;
                    case '\t':
                        ?? tLObject6 = new TLObject();
                        tLObject6.text = p(l(jSONObject, mmcVar));
                        arrayList.add(tLObject6);
                        continue;
                    case '\n':
                        ?? tLObject7 = new TLObject();
                        tLObject7.text = p(l(jSONObject, mmcVar));
                        arrayList.add(tLObject7);
                        continue;
                    case 11:
                        ?? tLObject8 = new TLObject();
                        tLObject8.text = p(l(jSONObject, mmcVar));
                        arrayList.add(tLObject8);
                        continue;
                    case '\f':
                        ?? tLObject9 = new TLObject();
                        tLObject9.text = p(l(jSONObject, mmcVar));
                        arrayList.add(tLObject9);
                        continue;
                    case '\r':
                        ?? tLObject10 = new TLObject();
                        tLObject10.text = p(l(jSONObject, mmcVar));
                        arrayList.add(tLObject10);
                        continue;
                    case 14:
                        arrayList.add(new TLObject());
                        continue;
                    case 15:
                    case 16:
                        if ("ol".equals(jSONObject.optString("tag"))) {
                            dlcVar = new glc();
                            JSONArray jSONArray3 = jSONObject.getJSONArray("content");
                            for (int i4 = 0; i4 < jSONArray3.length(); i4++) {
                                Object obj3 = jSONArray3.get(i4);
                                if (obj3 instanceof JSONObject) {
                                    JSONObject jSONObject3 = (JSONObject) obj3;
                                    if ("li".equals(jSONObject3.optString("tag"))) {
                                        JSONArray optJSONArray3 = jSONObject3.optJSONArray("content");
                                        if (f(optJSONArray3)) {
                                            ?? tLObject11 = new TLObject();
                                            tLObject11.text = k(optJSONArray3, mmcVar);
                                            dlcVar.items.add(tLObject11);
                                        } else {
                                            fmc fmcVar = new fmc();
                                            fmcVar.blocks.addAll(j(optJSONArray3, mmcVar));
                                            dlcVar.items.add(fmcVar);
                                        }
                                    }
                                }
                            }
                        } else {
                            dlcVar = new dlc();
                            JSONArray jSONArray4 = jSONObject.getJSONArray("content");
                            for (int i5 = 0; i5 < jSONArray4.length(); i5++) {
                                Object obj4 = jSONArray4.get(i5);
                                if (obj4 instanceof JSONObject) {
                                    JSONObject jSONObject4 = (JSONObject) obj4;
                                    if ("li".equals(jSONObject4.optString("tag"))) {
                                        JSONArray optJSONArray4 = jSONObject4.optJSONArray("content");
                                        if (f(optJSONArray4)) {
                                            ?? tLObject12 = new TLObject();
                                            tLObject12.text = k(optJSONArray4, mmcVar);
                                            dlcVar.items.add(tLObject12);
                                        } else {
                                            amc amcVar = new amc();
                                            amcVar.blocks.addAll(j(optJSONArray4, mmcVar));
                                            dlcVar.items.add(amcVar);
                                        }
                                    }
                                }
                            }
                        }
                        arrayList.add(dlcVar);
                        continue;
                    case 17:
                        jlc h = h(jSONObject, mmcVar);
                        if (h != null) {
                            arrayList.add(h);
                            break;
                        } else {
                            continue;
                        }
                    case 18:
                        llc llcVar = new llc();
                        urc urcVar2 = new urc();
                        urcVar2.text = p(l(jSONObject, mmcVar));
                        llcVar.text = urcVar2;
                        llcVar.language = "";
                        arrayList.add(llcVar);
                        continue;
                    case 24:
                        slc slcVar = new slc();
                        slcVar.bordered = true;
                        slcVar.striped = true;
                        String optString5 = jSONObject.optString("title");
                        if (optString5 != null) {
                            str = optString5;
                        }
                        slcVar.title = p(c(m(str), jSONObject));
                        slcVar.rows.addAll(n(jSONObject.getJSONArray("content"), mmcVar));
                        arrayList.add(slcVar);
                        continue;
                    case 25:
                        ?? tLObject13 = new TLObject();
                        tLObject13.text = p(l(jSONObject, mmcVar));
                        urc urcVar3 = new urc();
                        urcVar3.text = tLObject13.text;
                        tLObject13.text = urcVar3;
                        arrayList.add(tLObject13);
                        continue;
                    case 26:
                        mkc mkcVar2 = new mkc();
                        JSONArray optJSONArray5 = jSONObject.optJSONArray("content");
                        if (optJSONArray5 == null) {
                            mkcVar = null;
                        } else {
                            int i6 = 0;
                            while (true) {
                                if (i6 < optJSONArray5.length()) {
                                    Object obj5 = optJSONArray5.get(i6);
                                    if (obj5 instanceof JSONObject) {
                                        JSONObject jSONObject5 = (JSONObject) obj5;
                                        if ("summary".equals(jSONObject5.optString("tag"))) {
                                            mkcVar2.title = p(l(jSONObject5, mmcVar));
                                            optJSONArray5.remove(i6);
                                        }
                                    }
                                    i6++;
                                }
                            }
                            mkcVar2.blocks.addAll(j(optJSONArray5, mmcVar));
                            mkcVar2.open = jSONObject.has("open");
                            mkcVar = mkcVar2;
                        }
                        if (mkcVar != null) {
                            arrayList.add(mkcVar);
                            break;
                        } else {
                            continue;
                        }
                    default:
                        if (optJSONArray != null) {
                            arrayList.addAll(j(optJSONArray, mmcVar));
                            break;
                        } else {
                            continue;
                        }
                }
            }
        }
        return arrayList;
    }

    public final urc k(JSONArray jSONArray, mmc mmcVar) {
        char c;
        ArrayList<urc> arrayList = new ArrayList<>();
        for (int i = 0; i < jSONArray.length(); i++) {
            Object obj = jSONArray.get(i);
            if (obj instanceof String) {
                arrayList.add(m((String) obj));
            } else {
                JSONObject jSONObject = (JSONObject) obj;
                String optString = jSONObject.optString("tag");
                optString.getClass();
                switch (optString.hashCode()) {
                    case -891980137:
                        if (optString.equals("strong")) {
                            c = 0;
                            break;
                        }
                        c = 65535;
                        break;
                    case 97:
                        if (optString.equals("a")) {
                            c = 1;
                            break;
                        }
                        c = 65535;
                        break;
                    case 98:
                        if (optString.equals("b")) {
                            c = 2;
                            break;
                        }
                        c = 65535;
                        break;
                    case 105:
                        if (optString.equals("i")) {
                            c = 3;
                            break;
                        }
                        c = 65535;
                        break;
                    case 112:
                        if (optString.equals("p")) {
                            c = 4;
                            break;
                        }
                        c = 65535;
                        break;
                    case 115:
                        if (optString.equals("s")) {
                            c = 5;
                            break;
                        }
                        c = 65535;
                        break;
                    case 3152:
                        if (optString.equals("br")) {
                            c = 6;
                            break;
                        }
                        c = 65535;
                        break;
                    case 104387:
                        if (optString.equals("img")) {
                            c = 7;
                            break;
                        }
                        c = 65535;
                        break;
                    case 111267:
                        if (optString.equals("pre")) {
                            c = '\b';
                            break;
                        }
                        c = 65535;
                        break;
                    case 114240:
                        if (optString.equals("sub")) {
                            c = '\t';
                            break;
                        }
                        c = 65535;
                        break;
                    case 114254:
                        if (optString.equals("sup")) {
                            c = '\n';
                            break;
                        }
                        c = 65535;
                        break;
                    case 3059181:
                        if (optString.equals("code")) {
                            c = 11;
                            break;
                        }
                        c = 65535;
                        break;
                    case 3344077:
                        if (optString.equals("mark")) {
                            c = '\f';
                            break;
                        }
                        c = 65535;
                        break;
                    default:
                        c = 65535;
                        break;
                }
                urc urcVar = null;
                urcVar = null;
                urcVar = null;
                switch (c) {
                    case 0:
                    case 2:
                        urc urcVar2 = new urc();
                        urcVar2.text = l(jSONObject, mmcVar);
                        urcVar = urcVar2;
                        break;
                    case 1:
                        String optString2 = jSONObject.optString("href");
                        if (optString2 == null) {
                            urcVar = l(jSONObject, mmcVar);
                            break;
                        } else if (optString2.startsWith("tel:")) {
                            ?? urcVar3 = new urc();
                            urcVar3.phone = optString2.substring(4);
                            urcVar3.text = l(jSONObject, mmcVar);
                            urcVar = urcVar3;
                            break;
                        } else if (optString2.startsWith("mailto:")) {
                            urc urcVar4 = new urc();
                            urcVar4.email = optString2.substring(7);
                            urcVar4.text = l(jSONObject, mmcVar);
                            urcVar = urcVar4;
                            break;
                        } else {
                            urc urcVar5 = new urc();
                            urcVar5.url = optString2;
                            urcVar5.text = l(jSONObject, mmcVar);
                            urcVar = urcVar5;
                            break;
                        }
                    case 3:
                        urc urcVar6 = new urc();
                        urcVar6.text = l(jSONObject, mmcVar);
                        urcVar = urcVar6;
                        break;
                    case 4:
                        if (!arrayList.isEmpty()) {
                            b((urc) c50.g(1, arrayList));
                        }
                        urcVar = l(jSONObject, mmcVar);
                        break;
                    case 5:
                        urc urcVar7 = new urc();
                        urcVar7.text = l(jSONObject, mmcVar);
                        urcVar = urcVar7;
                        break;
                    case 6:
                        if (!arrayList.isEmpty()) {
                            b((urc) c50.g(1, arrayList));
                            break;
                        }
                        break;
                    case 7:
                        if (!arrayList.isEmpty()) {
                            a((urc) c50.g(1, arrayList));
                        }
                        ?? urcVar8 = new urc();
                        String optString3 = jSONObject.optString("src");
                        if (optString3 != null) {
                            w6g w6gVar = new w6g();
                            w6gVar.a = this;
                            w6gVar.id = (-1) - mmcVar.photos.size();
                            w6gVar.b = optString3;
                            w6gVar.c.add(optString3);
                            try {
                                w6gVar.d = Integer.parseInt(jSONObject.optString("width"));
                            } catch (Exception unused) {
                            }
                            try {
                                w6gVar.e = Integer.parseInt(jSONObject.optString("height"));
                            } catch (Exception unused2) {
                            }
                            urcVar8.url = optString3;
                            mmcVar.photos.add(w6gVar);
                            int i2 = w6gVar.d;
                            if (i2 == 0) {
                                i2 = w6gVar.e;
                                w6gVar.d = i2;
                            }
                            if (w6gVar.e == 0) {
                                w6gVar.e = i2;
                            }
                            try {
                                urcVar8.w = Integer.parseInt(jSONObject.optString("width"));
                            } catch (Exception unused3) {
                            }
                            try {
                                urcVar8.h = Integer.parseInt(jSONObject.optString("height"));
                            } catch (Exception unused4) {
                            }
                            int i3 = urcVar8.w;
                            if (i3 == 0) {
                                i3 = urcVar8.h;
                                urcVar8.w = i3;
                            }
                            if (urcVar8.h == 0) {
                                urcVar8.h = i3;
                            }
                            urcVar8.photo_id = w6gVar.id;
                            urcVar = urcVar8;
                            break;
                        }
                        break;
                    case '\b':
                    case 11:
                        urc urcVar9 = new urc();
                        urcVar9.text = l(jSONObject, mmcVar);
                        urcVar = urcVar9;
                        break;
                    case '\t':
                        urc urcVar10 = new urc();
                        urcVar10.text = l(jSONObject, mmcVar);
                        urcVar = urcVar10;
                        break;
                    case '\n':
                        urc urcVar11 = new urc();
                        urcVar11.text = l(jSONObject, mmcVar);
                        urcVar = urcVar11;
                        break;
                    case '\f':
                        urc urcVar12 = new urc();
                        urcVar12.text = l(jSONObject, mmcVar);
                        urcVar = urcVar12;
                        break;
                    default:
                        urcVar = l(jSONObject, mmcVar);
                        break;
                }
                if (urcVar != null) {
                    arrayList.add(c(urcVar, jSONObject));
                }
            }
        }
        if (arrayList.isEmpty()) {
            return new urc();
        }
        if (arrayList.size() == 1) {
            return arrayList.get(0);
        }
        urc urcVar13 = new urc();
        urcVar13.texts = arrayList;
        return urcVar13;
    }

    public final urc l(JSONObject jSONObject, mmc mmcVar) {
        urc c = c(k(jSONObject.getJSONArray("content"), mmcVar), jSONObject);
        if (jSONObject.has("bold")) {
            urc urcVar = new urc();
            urcVar.text = c;
            c = urcVar;
        }
        if (jSONObject.has("italic")) {
            urc urcVar2 = new urc();
            urcVar2.text = c;
            return urcVar2;
        }
        return c;
    }

    public final ArrayList n(JSONArray jSONArray, mmc mmcVar) {
        JSONObject jSONObject;
        String optString;
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < jSONArray.length(); i++) {
            Object obj = jSONArray.get(i);
            if (obj instanceof JSONObject) {
                JSONObject jSONObject2 = (JSONObject) obj;
                if ("tr".equals(jSONObject2.optString("tag"))) {
                    lmc lmcVar = new lmc();
                    JSONArray jSONArray2 = jSONObject2.getJSONArray("content");
                    for (int i2 = 0; i2 < jSONArray2.length(); i2++) {
                        Object obj2 = jSONArray2.get(i2);
                        if ((obj2 instanceof JSONObject) && (optString = (jSONObject = (JSONObject) obj2).optString("tag")) != null && ("td".equals(optString) || "th".equals(optString))) {
                            ?? tLObject = new TLObject();
                            tLObject.header = "th".equals(optString);
                            try {
                                tLObject.colspan = Integer.parseInt(jSONObject.optString("colspan"));
                                tLObject.flags |= 2;
                            } catch (Exception unused) {
                            }
                            try {
                                tLObject.rowspan = Integer.parseInt(jSONObject.optString("rowspan"));
                                tLObject.flags |= 4;
                            } catch (Exception unused2) {
                            }
                            tLObject.text = p(k(jSONObject.getJSONArray("content"), mmcVar));
                            if (jSONObject.has("bold") || tLObject.header) {
                                urc urcVar = new urc();
                                urcVar.text = tLObject.text;
                                tLObject.text = urcVar;
                            }
                            if (jSONObject.has("italic")) {
                                urc urcVar2 = new urc();
                                urcVar2.text = tLObject.text;
                                tLObject.text = urcVar2;
                            }
                            tLObject.align_center = jSONObject.has("xcenter");
                            lmcVar.cells.add(tLObject);
                        }
                    }
                    arrayList.add(lmcVar);
                } else {
                    JSONArray optJSONArray = jSONObject2.optJSONArray("content");
                    if (optJSONArray != null) {
                        arrayList.addAll(n(optJSONArray, mmcVar));
                    }
                }
            }
        }
        return arrayList;
    }
}
