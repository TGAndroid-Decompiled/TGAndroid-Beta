package defpackage;

import java.util.UUID;
public final class xr2 implements tu4 {
    public final byte a;
    public final Object b;

    public xr2(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final Object invoke() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((gs2) obj).reportFullyDrawn();
                return null;
            case 1:
                ((om4) obj).a.await();
                return vgc.a;
            default:
                ((lkc) obj).getClass();
                UUID randomUUID = UUID.randomUUID();
                randomUUID.getClass();
                String uuid = randomUUID.toString();
                uuid.getClass();
                return uuid;
        }
    }
}
