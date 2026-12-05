# Crime City

A text adventure game in Java, made for the POO & IHM 1 project.

## The story

It is midnight in Crime City. You are a police officer, and in this city some people have magic powers.

The phone rings in the middle of the night: your sister has been kidnapped by a trafficker who is also a sorcerer. He is keeping her at the top of a tower, behind an old warehouse. At sunrise he will leave the city with her.

You have until 6 a.m. to find her. Every action takes time, so choose your moves carefully.

## The places

- home: your apartment, where the game starts. There is a scroll that teaches the Detect spell.
- street: a dark street that leads to all the other places.
- police: your police station. Your colleague and the team are searching on their side.
- bar: your informant is waiting here. There is also an attack scroll and a mana potion.
- alley: a thug keeps the key of the warehouse.
- warehouse: locked with a key. A guard can stun you. There is a health potion, a healing scroll and a hidden note.
- tower: locked with a code. The sorcerer keeps your sister here.

## The characters

- Hero (magician): a police officer who can learn spells.
- Colleague: searches with the team and comes as backup at the end.
- Informant: a criminal who works with the police. He gives you the code of the tower.
- Thug: an enemy who keeps the warehouse key.
- Guard: an enemy who can stun you.
- Sorcerer (trafficker): the kidnapper. He uses dark magic to fight.
- Sister: the person you must rescue.

## How to win

Defeat the sorcerer at the top of the tower and stay with your sister. You call your colleagues, the police arrive and the sorcerer is arrested.

## How to lose

- You have no health left.
- The sun rises before you rescue your sister.

## Commands

The game starts with 360 minutes before sunrise. Each command takes some time. A command that fails takes no time.

- `GO <place>`: go to another place (for the tower: `GO tower <code>`). 20 min
- `ATTACK <enemy> [WITH <spell>]`: attack an enemy, with or without a spell. 10 min
- `CAST <spell>`: cast a spell you have learned. 10 min
- `TALK <character>`: talk to someone. 5 min
- `USE <item>`: use an item. 5 min
- `TAKE <item>`: put an item in your backpack. 2 min
- `DROP <item>`: leave an item here. 2 min
- `LOOK`: describe the place. 2 min
- `STATUS`: show your health, mana and backpack. 0 min
- `HELP`: show the commands. 0 min
- `QUIT`: quit the game. 0 min