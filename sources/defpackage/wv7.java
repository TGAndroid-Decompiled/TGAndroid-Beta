package defpackage;

import java.lang.reflect.Modifier;
import java.nio.ByteBuffer;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.logging.Level;
import java.util.logging.Logger;
public abstract class wv7 {
    public static final Logger a = Logger.getLogger(wv7.class.getName());
    public static final HashMap b = new HashMap();

    static {
        HashSet hashSet = new HashSet();
        hashSet.add(wb3.class);
        hashSet.add(jx9.class);
        hashSet.add(qg0.class);
        hashSet.add(t94.class);
        hashSet.add(vv7.class);
        hashSet.add(zz8.class);
        hashSet.add(v40.class);
        hashSet.add(u94.class);
        hashSet.add(cv3.class);
        hashSet.add(nb3.class);
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            Class cls = (Class) it.next();
            rg3 rg3Var = (rg3) cls.getAnnotation(rg3.class);
            int[] tags = rg3Var.tags();
            int objectTypeIndication = rg3Var.objectTypeIndication();
            Map map = (Map) b.get(Integer.valueOf(objectTypeIndication));
            if (map == null) {
                map = new HashMap();
            }
            for (int i : tags) {
                map.put(Integer.valueOf(i), cls);
            }
            b.put(Integer.valueOf(objectTypeIndication), map);
        }
    }

    public static qg0 a(int i, ByteBuffer byteBuffer) {
        qg0 qg0Var;
        int i2 = vwe.i(byteBuffer);
        Integer valueOf = Integer.valueOf(i);
        HashMap hashMap = b;
        Map map = (Map) hashMap.get(valueOf);
        if (map == null) {
            map = (Map) hashMap.get(-1);
        }
        Class cls = (Class) map.get(Integer.valueOf(i2));
        Logger logger = a;
        if (cls != null && !cls.isInterface() && !Modifier.isAbstract(cls.getModifiers())) {
            try {
                qg0Var = (qg0) cls.newInstance();
            } catch (Exception e) {
                logger.log(Level.SEVERE, "Couldn't instantiate BaseDescriptor class " + cls + " for objectTypeIndication " + i + " and tag " + i2, (Throwable) e);
                knb.h(e);
                return null;
            }
        } else {
            logger.warning("No ObjectDescriptor found for objectTypeIndication " + Integer.toHexString(i) + " and tag " + Integer.toHexString(i2) + " found: " + cls);
            qg0Var = new Object();
        }
        qg0Var.a = i2;
        int a2 = vwe.a(byteBuffer.get());
        qg0Var.b = a2 & 127;
        int i3 = 1;
        while ((a2 >>> 7) == 1) {
            a2 = vwe.a(byteBuffer.get());
            i3++;
            qg0Var.b = (qg0Var.b << 7) | (a2 & 127);
        }
        qg0Var.c = i3;
        ByteBuffer slice = byteBuffer.slice();
        slice.limit(qg0Var.b);
        qg0Var.b(slice);
        byteBuffer.position(byteBuffer.position() + qg0Var.b);
        return qg0Var;
    }
}
