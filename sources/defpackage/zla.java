package defpackage;
public final class zla implements Runnable {
    public final byte a;
    public final dma b;
    public final int c;
    public final String d;

    public zla(dma dmaVar, int i, String str) {
        this.a = (byte) 1;
        this.b = dmaVar;
        this.c = i;
        this.d = str;
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zla.run():void");
    }

    public zla(dma dmaVar, String str, int i, byte b) {
        this.a = b;
        this.b = dmaVar;
        this.d = str;
        this.c = i;
    }
}
