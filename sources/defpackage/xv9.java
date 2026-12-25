package defpackage;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
public final class xv9 {
    public static ArrayList d;
    public final int a;
    public final String b;
    public final List c;

    public xv9(int i, String str, String... strArr) {
        this.a = i;
        this.b = str;
        this.c = Arrays.asList(strArr);
    }

    public static ArrayList a(String str) {
        String trim;
        if (str == null) {
            trim = "";
        } else {
            trim = str.trim();
        }
        if (trim.startsWith("/")) {
            trim = trim.substring(1);
        }
        String lowerCase = trim.toLowerCase();
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = d;
        if (arrayList2 == null) {
            ArrayList arrayList3 = new ArrayList();
            d = arrayList3;
            arrayList3.add(new xv9(2131231568, uo6.M0(2131753983, null), "#", "/h1", "/header", "/title", "/heading"));
            d.add(new xv9(2131231569, uo6.M0(2131753982, null), "##", "/h2"));
            d.add(new xv9(2131231570, uo6.M0(2131753981, null), "###", "/h3"));
            d.add(new xv9(2131231571, uo6.M0(2131753980, null), "####", "/h4"));
            d.add(new xv9(2131231572, uo6.M0(2131753979, null), "#####", "/h5"));
            d.add(new xv9(2131231573, uo6.M0(2131753978, null), "######", "/h6"));
            d.add(new xv9(2131231590, uo6.M0(2131753949, null), "|", "/quote"));
            d.add(new xv9(2131231589, uo6.M0(2131753950, null), "/pullquote"));
            d.add(new xv9(2131231561, uo6.M0(2131754008, null), "```", "/code", "/pre", "/preformatted"));
            d.add(new xv9(2131231564, uo6.M0(2131753985, null), "/footer"));
            d.add(new xv9(2131231574, uo6.M0(2131754004, null), "-", "/list"));
            d.add(new xv9(2131231586, uo6.M0(2131754001, null), "1."));
            d.add(new xv9(2131231607, uo6.M0(2131753957, null), "[]", "/todo", "/checklist"));
            d.add(new xv9(2131231562, uo6.M0(2131753999, null), ">", "/toggle", "/details"));
            d.add(new xv9(2131231558, uo6.M0(2131745572, null), "/button"));
            d.add(new xv9(2131231594, uo6.M0(2131754000, null), "/table"));
            d.add(new xv9(2131231579, uo6.M0(2131754002, null), "/math", "/latex", "/expression"));
            d.add(new xv9(2131231563, uo6.M0(2131754006, null), "---"));
            d.add(new xv9(2131231580, uo6.M0(2131754005, null), "/image", "/pic", "/picture", "/photo", "/img", "/media"));
            d.add(new xv9(2131231580, uo6.M0(2131753998, null), "/video", "/vid", "/media"));
            d.add(new xv9(2131231556, uo6.M0(2131754007, null), "/audio", "/music", "/media"));
            d.add(new xv9(2131231578, uo6.M0(2131754003, null), "/map", "/location", "/venue"));
            arrayList2 = d;
        }
        int size = arrayList2.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList2.get(i);
            i++;
            xv9 xv9Var = (xv9) obj;
            if (!lowerCase.isEmpty()) {
                String[] split = xv9Var.b.toLowerCase().split(" ");
                int length = split.length;
                int i2 = 0;
                while (true) {
                    if (i2 < length) {
                        if (split[i2].startsWith(lowerCase)) {
                            break;
                        }
                        i2++;
                    } else {
                        for (String str2 : xv9Var.c) {
                            String lowerCase2 = str2.toLowerCase();
                            if (lowerCase2.startsWith("/")) {
                                lowerCase2 = lowerCase2.substring(1);
                            }
                            if (lowerCase2.startsWith(lowerCase)) {
                            }
                        }
                    }
                }
            }
            arrayList.add(xv9Var);
        }
        return arrayList;
    }
}
