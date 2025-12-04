import java.awt.*;
import java.io.File;
import javax.sound.sampled.AudioInputStream;
import javax.sound.sampled.AudioSystem;
import javax.sound.sampled.Clip;

class Main {
    // Size and position of Kirby
    static int xsize = -100;
    static int ysize = 100;
    static int xpos = 200;
    static int ypos = 500;
    // Length of line
    static int l;
    // Angles of arc
    static int sa = 90;
    static int fa = 270;
    // Hand
    static Figure hand = new Figure(xpos + 10, ypos - 18);
    static Figure handoutline = new Figure(xpos + 10, ypos - 18);
    // Foot
    static Figure foot = new Figure(xpos + (Math.abs(xsize) - 15), ypos + ysize);
    static Figure footoutline = new Figure(xpos + (Math.abs(xsize) - 15), ypos + ysize);
    // Body
    static Figure body = new Figure(xpos, ypos);
    static Figure outline = new Figure(xpos, ypos);
    // Eyes
    static Figure blueeye = new Figure(xpos + (Math.abs(xsize) - 15), ypos - 35);
    static Figure blackeye = new Figure(xpos + (Math.abs(xsize) - 15), ypos - 43);
    static Figure whiteeye = new Figure(xpos + (Math.abs(xsize) - 21), ypos - 51);
    static Figure blueoutline = new Figure(xpos + (Math.abs(xsize) - 21), ypos - 51);
    static Figure blackoutline = new Figure(xpos + (Math.abs(xsize) - 15), ypos - 35);
    // Mouth
    static Figure mouth = new Figure(xpos + Math.abs(xsize) - 20, ypos + 20);
    // Tongue
    static Figure tongue = new Figure(xpos + Math.abs(xsize) - 20, ypos + 25);
    // Cheek
    static Figure cheek = new Figure(xpos + Math.abs(xsize) - 40, ypos + 15);
    static Figure cheekoutline = new Figure(xpos + Math.abs(xsize) - 40, ypos + 15);

    public static void main(String[] args) {
        // Sound variables
        String directory = "17KirbyDanceTrimmed.wav";
        play(directory);
        // JOptionPane.showMessageDialog(null, "Enter 'OK' to stop playing music.");
        // Dimensions of picture
        int width = 1000;
        int height = 1000;
        // Kirby array
        // Figure kirby[] = new Figure[10];
        Picture picture = new Picture("Java Project (Kirby)", width, height);

        // Kirby Victory Dance
        background(picture);
        moveLeft(picture, 200, 5, 200, 500);
        sa = 90;
        fa = 270;
        drawKirby(picture);
        picture.pause(50);
        jump(picture, 10);
        moveRight(picture, 200, 5, 405, 500);
        moveLeft(picture, 200, 5, 405, 500);
        drawKirby(picture);
        moveHand(picture, 40, 18, 50);

        // Figure text = new Figure(500, 50);
        // Font small = new Font("Arial", Font.PLAIN, 1000);
        // text.drawString("Kirby", 500, 500, small);

        // Initial length
        // l = 20;
        // sa = 45;
        // fa = 135;
        // drawWarpStar(picture);
    }

    // Creates background
    public static void background(Picture picture) {
        Color skyblue = new Color(102, 181, 255);
        Color lightbrown = new Color(226, 157, 33);
        Color green = new Color(12, 136, 2);
        Color darkgreen = new Color(3, 76, 1);

        Figure sky = new Figure(0, 0);
        sky.setColor(skyblue);
        sky.setFilled(true);
        sky.draw(1000, 0);
        sky.draw(0, 275);
        sky.draw(-1000, 0);
        sky.draw(0, -275);
        picture.add(sky);

        Figure darkgrass = new Figure(0, 275);
        darkgrass.setColor(darkgreen);
        darkgrass.setFilled(true);
        darkgrass.draw(1000, 0);
        darkgrass.draw(0, 100);
        darkgrass.draw(-1000, 0);
        darkgrass.draw(0, -100);
        picture.add(darkgrass);

        Figure grass = new Figure(0, 375);
        grass.setColor(green);
        grass.setFilled(true);
        grass.draw(1000, 0);
        grass.draw(0, 255);
        grass.draw(-1000, 0);
        grass.draw(0, -255);
        picture.add(grass);

        Figure ground = new Figure(0, 628);
        ground.setColor(lightbrown);
        ground.setFilled(true);
        ground.draw(1000, 0);
        ground.draw(0, 400);
        ground.draw(-1000, 0);
        ground.draw(0, -400);
        picture.add(ground);
    }

    // Creates Kirby
    public static void drawKirby(Picture picture) {
        background(picture);
        // Custom colors
        // Pink
        Color lightpink = new Color(255, 185, 227);
        Color darkpink = new Color(167, 48, 99);
        Color pink = new Color(233, 39, 84);
        Color rosepink = new Color(255, 105, 171);
        Color darkrosepink = new Color(255, 111, 175);
        // Blue
        Color blue = new Color(38, 78, 215);
        Color lightblue = new Color(46, 83, 183);
        // Red
        Color darkred = new Color(100, 11, 27);
        Color red = new Color(204, 27, 59);

        // Kirby
        // Hands
        hand = new Figure(xpos + 10, ypos - 18);
        hand.setColor(lightpink);
        hand.drawArc(40, 25, sa, fa);
        hand.move(Math.abs(xsize) + 80, 0);
        hand.drawArc(-40, -25, sa, fa);
        hand.setFilled(true);
        picture.add(hand);

        // Hand Outline
        handoutline = new Figure(xpos + 10, ypos - 18);
        handoutline.setLineWidth(10);
        handoutline.setColor(darkpink);
//        sa = 90;
//        fa = 270;
        handoutline.drawArc(40, 25, sa, fa);
        handoutline.move(Math.abs(xsize) + 80, 0);
        handoutline.drawArc(-40, -25, sa, fa);
        picture.add(handoutline);

        // Feet
        foot = new Figure(xpos + (Math.abs(xsize) - 15), ypos + ysize);
        foot.setColor(pink);
        sa = 0;
        fa = 360;
        foot.drawArc(45, 25, sa, fa);
        foot.move(Math.abs(xsize) / 2.0 - 30, 0);
        foot.drawArc(-45, 25, sa, fa);
        foot.setFilled(true);
        picture.add(foot);

        // Feet Outline
        footoutline = new Figure(xpos + (Math.abs(xsize) - 15), ypos + ysize);
        footoutline.setLineWidth(10);
        footoutline.setColor(darkpink);
        footoutline.drawArc(45, 25, 0, 360);
        footoutline.move(Math.abs(xsize) / 2.0 - 30, 0);
        footoutline.drawArc(-45, 25, 0, 360);
        picture.add(footoutline);

        // Kirby Body
        body = new Figure(xpos, ypos);
        body.setColor(lightpink);
        sa = 0;
        fa = 360;
        body.drawArc(xsize, ysize, sa, fa);
        body.setFilled(true);
        picture.add(body);
        // moveRight(picture, body);

        //  Kirby Body Outline
        outline = new Figure(xpos, ypos);
        outline.setLineWidth(10);
        outline.setColor(darkpink);
        sa = 0;
        fa = 360;
        outline.drawArc(xsize, ysize, sa, fa);
        // outline.move(0, 30);
        // outline.drawArc(-xsize, -ysize, sa, fa);
        picture.add(outline);

        // Eyes
        // Blue
        for (int i = 0; i <= 90; i += 60) {
            blueeye = new Figure(xpos + (Math.abs(xsize) - 15), ypos - 35);
            if (i == 0) {
                blueeye.move(i, 0);
            }
            else {
                blueeye.move(i, 0);
            }
            blueeye.setColor(blue);
            sa = 0;
            fa = 180;
            blueeye.drawArc(15, -35, sa, fa);
            blueeye.setFilled(true);
            picture.add(blueeye);

            // Black
            blackeye = new Figure(xpos + (Math.abs(xsize) - 15), ypos - 43);
            blackeye.move(i, 0);
            blackeye.setColor(Color.black);
            fa = 360;
            blackeye.drawArc(15, -25, sa, fa);
            blackeye.setFilled(true);
            picture.add(blackeye);

            // White
            whiteeye = new Figure(xpos + (Math.abs(xsize) - 21), ypos - 51);
            whiteeye.move(i, 0);
            whiteeye.setColor(Color.white);
            whiteeye.drawArc(9, -12, sa, fa);
            whiteeye.setFilled(true);
            picture.add(whiteeye);

            // Blue Outline
            blueoutline = new Figure(xpos + (Math.abs(xsize) - 21), ypos - 51);
            blueoutline.move(i, 0);
            blueoutline.setLineWidth(4);
            blueoutline.setColor(lightblue);
            blueoutline.drawArc(9, -12, sa, fa);
            picture.add(blueoutline);

            // Black Outline
            blackoutline = new Figure(xpos + (Math.abs(xsize) - 15), ypos - 35);
            blackoutline.move(i, 0);
            blackoutline.setLineWidth(5);
            blackoutline.drawArc(15, -35, sa, fa);
            picture.add(blackoutline);
        }

        // Mouth
        mouth = new Figure(xpos + Math.abs(xsize) - 20, ypos + 20);
        mouth.setColor(darkred);
        sa = 180;
        mouth.drawArc(20, 25, sa, fa);
        mouth.drawArc(-20, -12, sa, fa);
        mouth.setFilled(true);
        picture.add(mouth);

        // Tongue
        tongue = new Figure(xpos + Math.abs(xsize) - 20, ypos + 25);
        tongue.setColor(red);
        tongue.drawArc(20, 20, sa, fa);
        tongue.drawArc(-20, -5, sa, fa);
        tongue.setFilled(true);
        picture.add(tongue);

        // Cheeks
        for (int i = 0; i <= 110; i += 110) {
            cheek = new Figure(xpos + Math.abs(xsize) - 40, ypos + 15);
            cheek.setColor(rosepink);
            cheek.move(i, 0);
            sa = 0;
            cheek.drawArc(15, 10, sa, fa);
            cheek.setFilled(true);
            picture.add(cheek);
        }

        // Cheek Outline
        for (int i = 0; i <= 110; i += 110) {
            cheekoutline = new Figure(xpos + Math.abs(xsize) - 40, ypos + 15);
            cheekoutline.setColor(darkrosepink);
            cheekoutline.setLineWidth(3);
            cheekoutline.move(i, 0);
            cheekoutline.drawArc(15, 10, sa, fa);
            picture.add(cheekoutline);
            // System.out.println("cheek");
        }

    }

    // Creates Kirby's Warpstar
    public static void drawWarpStar(Picture picture) {
        // Yellow
        Color gold = new Color(255, 237, 79);
        // Warp Star
        Figure warpstar = new Figure(xpos, ypos + 100);
        warpstar.setLineWidth(3);
        warpstar.setColor(gold);

        warpstar.draw(l, -l * 2);
        warpstar.drawArc(-20, 25, sa, fa);
        warpstar.draw(l, l * 2);

        warpstar.draw(l * 2, l / 2.0);
        sa = 120;
        fa = 225;
        warpstar.drawArc(-20, 25, sa, fa);
        warpstar.draw(-l * 2, l / 2.0);
        picture.add(warpstar);

        warpstar.draw(l, l * 2);
        warpstar.drawArc(-20, 25, 45, 135);
        warpstar.draw(l, l * 2);
    }

    // Removes Kirby from picture
    public static void removeKirby(Picture picture) {
        Figure wb = new Figure(0,0);
        wb.draw(1000,0);wb.draw(0,900);
        wb.draw(-1000,0);
        wb.setFilled(true);
        wb.setColor(Figure.WHITE);
        picture.pause(25);
        picture.add(wb);
    }

    // Moves Kirby to the right
    public static void moveRight(Picture picture, int pixels, int speed, int xp, int yp) {
        for (int i = 0; i < pixels; i += speed) {
            // Initial position and size
            xpos = 405 + i;
            ypos = 500;
            xsize = -100;
            ysize = 100;
            // Initial arc angles
            sa = 90;
            fa = 270;
            drawKirby(picture);
            removeKirby(picture);
        }
    }

    // Moves Kirby to the left
    public static void moveLeft(Picture picture, int pixels, int speed, int xp, int yp) {
        for (int i = pixels; i > 0; i -= speed) {
            // Initial position and size
            xpos = xp + i;
            ypos = yp;
            xsize = -100;
            ysize = 100;
            // Initial arc angles
            sa = 90;
            fa = 270;
            drawKirby(picture);
            removeKirby(picture);
        }
    }

    // Makes Kirby jump in path of semicircle
    public static void jump(Picture picture, int delay) {
        for (int i = 0; i <= 600; i += 25) {
            // Initial position and size
            xpos = (int) (-100 * Math.cos(i) + 305);
            ypos = (int) (150 * Math.sin(i) + 500);
            xsize = -100;
            ysize = 100;
            // Initial arc angles
            sa = 90;
            fa = 270;
            drawKirby(picture);
            picture.pause(delay);
            removeKirby(picture);
        }
    }

    public static void moveHand(Picture picture, int xp, int yp, int ydis) {
        Color lightpink = new Color(255, 185, 227);
        Color darkpink = new Color(167, 48, 99);
        Color pink = new Color(233, 39, 84);
        Color rosepink = new Color(255, 105, 171);
        Color darkrosepink = new Color(255, 111, 175);
        // Blue
        Color blue = new Color(38, 78, 215);
        Color lightblue = new Color(46, 83, 183);
        // Red
        Color darkred = new Color(100, 11, 27);
        Color red = new Color(204, 27, 59);

        picture.remove(hand);
        picture.remove(handoutline);
        hand = new Figure(xpos + xp, ypos - yp);
        hand.setColor(lightpink);
        hand.drawArc(40, 25, sa, fa);
        hand.move(Math.abs(xsize) + 15, ydis);
        hand.drawArc(-40, -25, sa, fa);
        hand.setFilled(true);
        picture.add(hand);

        handoutline = new Figure(xpos + xp, ypos - yp);
        handoutline.setLineWidth(10);
        handoutline.setColor(darkpink);
        handoutline.drawArc(40, 25, sa, fa);
        handoutline.move(Math.abs(xsize) + 15, ydis);
        handoutline.drawArc(-40, -25, sa, fa);
        picture.add(handoutline);

        // Kirby Body
        body = new Figure(xpos, ypos);
        body.setColor(lightpink);
        sa = 0;
        fa = 360;
        body.drawArc(xsize, ysize, sa, fa);
        body.setFilled(true);
        picture.add(body);

        //  Kirby Body Outline
        outline = new Figure(xpos, ypos);
        outline.setLineWidth(10);
        outline.setColor(darkpink);
        sa = 0;
        fa = 360;
        outline.drawArc(xsize, ysize, sa, fa);
        picture.add(outline);

        // Eyes
        // Blue
        for (int i = 0; i <= 90; i += 60) {
            blueeye = new Figure(xpos + (Math.abs(xsize) - 15), ypos - 35);
            if (i == 0) {
                blueeye.move(i, 0);
            }
            else {
                blueeye.move(i, 0);
            }
            blueeye.setColor(blue);
            sa = 0;
            fa = 180;
            blueeye.drawArc(15, -35, sa, fa);
            blueeye.setFilled(true);
            picture.add(blueeye);

            // Black
            blackeye = new Figure(xpos + (Math.abs(xsize) - 15), ypos - 43);
            blackeye.move(i, 0);
            blackeye.setColor(Color.black);
            fa = 360;
            blackeye.drawArc(15, -25, sa, fa);
            blackeye.setFilled(true);
            picture.add(blackeye);

            // White
            whiteeye = new Figure(xpos + (Math.abs(xsize) - 21), ypos - 51);
            whiteeye.move(i, 0);
            whiteeye.setColor(Color.white);
            whiteeye.drawArc(9, -12, sa, fa);
            whiteeye.setFilled(true);
            picture.add(whiteeye);

            // Blue Outline
            blueoutline = new Figure(xpos + (Math.abs(xsize) - 21), ypos - 51);
            blueoutline.move(i, 0);
            blueoutline.setLineWidth(4);
            blueoutline.setColor(lightblue);
            blueoutline.drawArc(9, -12, sa, fa);
            picture.add(blueoutline);

            // Black Outline
            blackoutline = new Figure(xpos + (Math.abs(xsize) - 15), ypos - 35);
            blackoutline.move(i, 0);
            blackoutline.setLineWidth(5);
            blackoutline.drawArc(15, -35, sa, fa);
            picture.add(blackoutline);
        }

        // Mouth
        mouth = new Figure(xpos + Math.abs(xsize) - 20, ypos + 20);
        mouth.setColor(darkred);
        sa = 180;
        mouth.drawArc(20, 25, sa, fa);
        mouth.drawArc(-20, -12, sa, fa);
        mouth.setFilled(true);
        picture.add(mouth);

        // Tongue
        tongue = new Figure(xpos + Math.abs(xsize) - 20, ypos + 25);
        tongue.setColor(red);
        tongue.drawArc(20, 20, sa, fa);
        tongue.drawArc(-20, -5, sa, fa);
        tongue.setFilled(true);
        picture.add(tongue);

        // Cheeks
        for (int i = 0; i <= 110; i += 110) {
            cheek = new Figure(xpos + Math.abs(xsize) - 40, ypos + 15);
            cheek.setColor(rosepink);
            cheek.move(i, 0);
            sa = 0;
            cheek.drawArc(15, 10, sa, fa);
            cheek.setFilled(true);
            picture.add(cheek);
        }

        // Cheek Outline
        for (int i = 0; i <= 110; i += 110) {
            cheekoutline = new Figure(xpos + Math.abs(xsize) - 40, ypos + 15);
            cheekoutline.setColor(darkrosepink);
            cheekoutline.setLineWidth(3);
            cheekoutline.move(i, 0);
            cheekoutline.drawArc(15, 10, sa, fa);
            picture.add(cheekoutline);
            // System.out.println("cheek");
        }
    }

    // Plays sound files
    public static void play(String directory) {
        try {
            File path = new File(directory);

            if (path.exists()) {
                AudioInputStream audioInput = AudioSystem.getAudioInputStream(path);
                Clip clip = AudioSystem.getClip();
                clip.open(audioInput);
                clip.start();
            }
            else {
                System.out.println("File not found");
            }
        }
        catch (Exception e) {
            System.out.println(e);
        }
    }
}