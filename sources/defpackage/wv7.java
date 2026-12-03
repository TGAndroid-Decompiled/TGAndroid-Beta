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
        hashSet.add(xb3.class);
        hashSet.add(jx9.class);
        hashSet.add(rg0.class);
        hashSet.add(u94.class);
        hashSet.add(vv7.class);
        hashSet.add(a09.class);
        hashSet.add(w40.class);
        hashSet.add(v94.class);
        hashSet.add(dv3.class);
        hashSet.add(ob3.class);
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            Class cls = (Class) it.next();
            sg3 sg3Var = (sg3) cls.getAnnotation(sg3.class);
            int[] tags = sg3Var.tags();
            int objectTypeIndication = sg3Var.objectTypeIndication();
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

    public static rg0 a(int i, ByteBuffer byteBuffer) {
        rg0 rg0Var;
        int i2 = uwe.i(byteBuffer);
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
                rg0Var = (rg0) cls.newInstance();
            } catch (Exception e) {
                logger.log(Level.SEVERE, "Couldn't instantiate BaseDescriptor class " + cls + " for objectTypeIndication " + i + " and tag " + i2, (Throwable) e);
                knb.h(e);
                return null;
            }
        } else {
            logger.warning("No ObjectDescriptor found for objectTypeIndication " + Integer.toHexString(i) + " and tag " + Integer.toHexString(i2) + " found: " + cls);
            rg0Var = new Object();
        }
        rg0Var.a = i2;
        int a2 = uwe.a(byteBuffer.get());
        rg0Var.b = a2 & 127;
        int i3 = 1;
        while ((a2 >>> 7) == 1) {
            a2 = uwe.a(byteBuffer.get());
            i3++;
            rg0Var.b = (rg0Var.b << 7) | (a2 & 127);
        }
        rg0Var.c = i3;
        ByteBuffer slice = byteBuffer.slice();
        slice.limit(rg0Var.b);
        rg0Var.b(slice);
        byteBuffer.position(byteBuffer.position() + rg0Var.b);
        return rg0Var;
    }
}
