package dev.crossoverfont;

import java.util.Locale;

public final class FontTextTransformer {
    private static final String ASCII =
        "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789";

    // Mathematical Sans-Serif Bold Italic
    private static final String RANKED =
        "𝘼𝘽𝘾𝘿𝙀𝙁𝙂𝙃𝙄𝙅𝙆𝙇𝙈𝙉𝙊𝙋𝙌𝙍𝙎𝙏𝙐𝙑𝙒𝙓𝙔𝙕" +
        "𝙖𝙗𝙘𝙙𝙚𝙛𝙜𝙝𝙞𝙟𝙠𝙡𝙢𝙣𝙤𝙥𝙦𝙧𝙨𝙩𝙪𝙫𝙬𝙭𝙮𝙯" +
        "𝟬𝟭𝟮𝟯𝟰𝟱𝟲𝟳𝟴𝟵";

    // Mathematical bold serif
    private static final String ROYAL =
        "𝐀𝐁𝐂𝐃𝐄𝐅𝐆𝐇𝐈𝐉𝐊𝐋𝐌𝐍𝐎𝐏𝐐𝐑𝐒𝐓𝐔𝐕𝐖𝐗𝐘𝐙" +
        "𝐚𝐛𝐜𝐝𝐞𝐟𝐠𝐡𝐢𝐣𝐤𝐥𝐦𝐧𝐨𝐩𝐪𝐫𝐬𝐭𝐮𝐯𝐰𝐱𝐲𝐳" +
        "𝟎𝟏𝟐𝟑𝟒𝟓𝟔𝟕𝟖𝟗";

    // Full-width Latin
    private static final String INFERNO =
        "ＡＢＣＤＥＦＧＨＩＪＫＬＭＮＯＰＱＲＳＴＵＶＷＸＹＺ" +
        "ａｂｃｄｅｆｇｈｉｊｋｌｍｎｏｐｑｒｓｔｕｖｗｘｙｚ" +
        "０１２３４５６７８９";

    // Mathematical sans-serif
    private static final String FROSTBITE =
        "𝖠𝖡𝖢𝖣𝖤𝖥𝖦𝖧𝖨𝖩𝖪𝖫𝖬𝖭𝖮𝖯𝖰𝖱𝖲𝖳𝖴𝖵𝖶𝖷𝖸𝖹" +
        "𝖺𝖻𝖼𝖽𝖾𝖿𝗀𝗁𝗂𝗃𝗄𝗅𝗆𝗇𝗈𝗉𝗊𝗋𝗌𝗍𝗎𝗏𝗐𝗑𝗒𝗓" +
        "𝟢𝟣𝟤𝟥𝟦𝟧𝟨𝟩𝟪𝟫";

    // Mathematical monospace
    private static final String CYBER =
        "𝙰𝙱𝙲𝙳𝙴𝙵𝙶𝙷𝙸𝙹𝙺𝙻𝙼𝙽𝙾𝙿𝚀𝚁𝚂𝚃𝚄𝚅𝚆𝚇𝚈𝚉" +
        "𝚊𝚋𝚌𝚍𝚎𝚏𝚐𝚑𝚒𝚓𝚔𝚕𝚖𝚗𝚘𝚙𝚚𝚛𝚜𝚝𝚞𝚟𝚠𝚡𝚢𝚣" +
        "𝟶𝟷𝟸𝟹𝟺𝟻𝟼𝟽𝟾𝟿";

    // Fraktur; legacy letterlike symbols fill several uppercase slots.
    private static final String GOTHIC =
        "𝔄𝔅ℭ𝔇𝔈𝔉𝔊ℌℑ𝔍𝔎𝔏𝔐𝔑𝔒𝔓𝔔ℜ𝔖𝔗𝔘𝔙𝔚𝔛𝔜ℨ" +
        "𝔞𝔟𝔠𝔡𝔢𝔣𝔤𝔥𝔦𝔧𝔨𝔩𝔪𝔫𝔬𝔭𝔮𝔯𝔰𝔱𝔲𝔳𝔴𝔵𝔶𝔷" +
        "0123456789";

    private FontTextTransformer() {}

    public static String transform(String input, FontStyle style) {
        if (input == null || input.isEmpty() || style == null || style == FontStyle.VANILLA) {
            return input;
        }

        if (style == FontStyle.RUNIC) {
            return toRunic(input);
        }

        String target = switch (style) {
            case RANKED -> RANKED;
            case ROYAL -> ROYAL;
            case INFERNO -> INFERNO;
            case FROSTBITE -> FROSTBITE;
            case CYBER -> CYBER;
            case GOTHIC -> GOTHIC;
            default -> ASCII;
        };

        int[] sourcePoints = ASCII.codePoints().toArray();
        int[] targetPoints = target.codePoints().toArray();
        if (sourcePoints.length != targetPoints.length) return input;

        StringBuilder result = new StringBuilder(input.length());
        input.codePoints().forEach(codePoint -> {
            int index = indexOf(sourcePoints, codePoint);
            if (index >= 0) result.appendCodePoint(targetPoints[index]);
            else result.appendCodePoint(codePoint);
        });
        return result.toString();
    }

    private static int indexOf(int[] values, int value) {
        for (int i = 0; i < values.length; i++) {
            if (values[i] == value) return i;
        }
        return -1;
    }

    private static String toRunic(String input) {
        String upper = input.toUpperCase(Locale.ROOT);
        StringBuilder result = new StringBuilder(upper.length());
        upper.codePoints().forEach(codePoint -> result.appendCodePoint(switch (codePoint) {
            case 'A' -> 0x16A8; // Ansuz
            case 'B' -> 0x16D2; // Berkanan
            case 'C', 'K', 'Q' -> 0x16B2; // Kaunan
            case 'D' -> 0x16DE; // Dagaz
            case 'E' -> 0x16D6; // Ehwaz
            case 'F' -> 0x16A0; // Fehu
            case 'G' -> 0x16B7; // Gebo
            case 'H' -> 0x16BA; // Hagalaz
            case 'I' -> 0x16C1; // Isaz
            case 'J', 'Y' -> 0x16C3; // Jera
            case 'L' -> 0x16DA; // Laguz
            case 'M' -> 0x16D7; // Mannaz
            case 'N' -> 0x16BE; // Naudiz
            case 'O' -> 0x16DF; // Othala
            case 'P' -> 0x16C8; // Perthro
            case 'R' -> 0x16B1; // Raidho
            case 'S' -> 0x16CA; // Sowilo
            case 'T' -> 0x16CF; // Tiwaz
            case 'U', 'V', 'W' -> 0x16A2; // Uruz
            case 'X', 'Z' -> 0x16C9; // Algiz
            default -> codePoint;
        }));
        return result.toString();
    }
}
