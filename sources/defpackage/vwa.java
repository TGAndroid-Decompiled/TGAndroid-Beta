package defpackage;
public final class vwa implements Runnable {
    public final byte a;
    public final ywa b;
    public final int c;
    public final String d;

    public vwa(ywa ywaVar, int i, String str) {
        this.a = (byte) 1;
        this.b = ywaVar;
        this.c = i;
        this.d = str;
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vwa.run():void");
    }

    public vwa(ywa ywaVar, String str, int i, byte b) {
        this.a = b;
        this.b = ywaVar;
        this.d = str;
        this.c = i;
    }
}
