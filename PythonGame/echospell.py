import random

# List of memory seeds (starting puzzles)
seeds = [
    "A day you lost your keys and found a hidden talent.",
    "A vacation where reality felt like a dream."
]

# Distraction deck (vote/anony add your own prompts in real play)
distractions = [
    "All animals can now fly—rewrite the puzzle with airborne motifs.",
    "Time reverses every 5 minutes; predictions must be backward.",
    "One character turns into a sentient cloud—poetic descriptions ensue."
]

# Function to generate a random haunts
def generate_haunt():
    return random.choice([
        "Unlock the gate with words: 'lost, found, renewed'.",
        "Bridge the silence: 'whisper, echo, harmony'."
    ])

# Game start
print("Welcome to Quantum Echospell!\n")
seed = random.choice(seeds)
print(f"Your Memory Seed: {seed}\n")

timeline = ["Present: Explore the first haunt."]
puzzles_solved = 0
max_tolls = 3  # Max divergences before game "loops"

while True:
    print(f"Current Timeline: {timeline}")
    if puzzles_solved >= 3:
        print("You've achieved a Closed Loop! Epilogue: Your echoes harmonize into a symphony of forget-me-nots.")
        break
    
    # Present a haunt
    haunt = generate_haunt()
    print(f"Haunt #{puzzles_solved + 1}: {haunt}")
    spell = input("Enter your 3-word echospell (e.g., lost found renewed): ").strip().lower()
    
    # Simple check (in a real game, AI could score creativity)
    if " " in spell and len(spell.split()) == 3:
        print("Haunt unlocked! Memory fragment: 'In the echo, I see myself clearer.'")
        puzzles_solved += 1
        
        # Introduce distraction (simulated vote)
        distraction = random.choice(distractions)
        if "fly" in distraction:
            timeline.append("Divergence: Flying cats interrupt the next haunt!")
    else:
        print("Paradox detected! Divergence caused.")
        timeline.append("Divergence: Echoes multiply—try again with a twist.")
    
    # Check for loop condition
    if len([t for t in timeline if "Divergence" in t]) > max_tolls:
        print("Quantum Loop: Time folds in on itself. Replay with a new seed?")
        new_seed = input("Type 'yes' to restart or 'no' to exit: ").lower()
        if new_seed == "yes":
            timeline = ["Present: Explore the first haunt."]
            puzzles_solved = 0
        else:
            break